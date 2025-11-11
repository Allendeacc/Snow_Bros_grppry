package Juego.Nivel;

import Efectos.EfectoDetenerEnemigos;
import Efectos.EfectoMasDanio;
import Efectos.EfectoVelocidad;
import Entidades.Bro.Bro;
import Entidades.Enemigos.Enemigo;
import Entidades.Entidad;
import Entidades.PowerUps.PowerUp;
import Grafica.ConstantesVista;
import Hilos.HiloEfectosPowerUps;
import Hilos.HiloMoviblesColisionantes;
import Hilos.HiloTiempo;
import Juego.ConstantesJuego;
import Juego.Jugador;
import Juego.ModosDeJuego.ModoDeJuego;
import Juego.SistemaDeColisiones;
import Observers.ObserverEfectos;
import Utilities.Pair;
import Visitor.MovibleColisionante;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.swing.SwingUtilities;

public class Nivel {
    private Bro bro;
    private Piso[] pisos;
    private SistemaDeColisiones sisColisiones;
    private final Map<Integer, Entidad> entidadesActivas;
    private final Map<Integer, MovibleColisionante> moviblesColisionantes;
    private final Map<Integer, Enemigo> enemigos;
    private final Map<Integer, Enemigo> enemigosMatables;
    private final Map<Integer, Entidad> entidadesPisables;
    private final CreadorEntidades creadorEntidades;
    private HiloMoviblesColisionantes hiloMoviblesColisionantes;
    private HiloEfectosPowerUps hiloEfectosYPowerUps;
    private Jugador jugadorActual;
    private int pisoActual;
    private ModoDeJuego modoDeJuego;
    private int nroDeNivel;

    private HiloTiempo hiloTiempo;
    private int cuentaRegresivaEvento;
    private boolean eventoPresente;

    private final Object lock = new Object();

    public Nivel(Piso[] pisos, CreadorEntidades creadorEntidades, int numeroDeNivel) {
        nroDeNivel = numeroDeNivel;
        pisoActual = 0;
        this.pisos = pisos;
        this.creadorEntidades = creadorEntidades;
        creadorEntidades.setNivel(this);
        entidadesActivas = new ConcurrentHashMap<>();
        moviblesColisionantes = new ConcurrentHashMap<>();
        enemigos = new ConcurrentHashMap<>();
        enemigosMatables = new ConcurrentHashMap<>();
        entidadesPisables = new ConcurrentHashMap<>();
        hiloMoviblesColisionantes = new HiloMoviblesColisionantes(this);
        hiloEfectosYPowerUps = new HiloEfectosPowerUps(this);
    }

    public Bro getBro(){
        return bro;
    }

    public void eliminarEntidad(Entidad entidad) {
        synchronized (entidadesActivas) {
            entidadesActivas.remove(entidad.getID());
        }
    }

    public void eliminarMovibleColisionante(MovibleColisionante movibleColisionante){
        synchronized (moviblesColisionantes) {
            moviblesColisionantes.remove(movibleColisionante.getID());
        }
    }

    public void eliminarEnemigo(Enemigo enemigo){
        // Si tenemos multiples hilos que se ejecutan (movibles y enemigos) para eliminar un enemigo (sin importar que sea el ultimo que lo comunique)
        synchronized(moviblesColisionantes){
            enemigos.remove(enemigo.getID());
        }
        
    }

    public void eliminarEnemigoMatable(Enemigo enemigo){
        synchronized(moviblesColisionantes){
            enemigosMatables.remove(enemigo.getID());
            Pair<Integer,Integer> posicion = enemigo.getPosition().clonePair();
            posicion.setFirst(posicion.getFirst()-enemigo.getHitBox()[0]/2);
            posicion.setSecond(posicion.getSecond()-enemigo.getHitBox()[1]/2+ConstantesVista.TAMANIO_TILES);
            spawnearPowerUp(posicion);
            if(enemigosMatables.isEmpty()){
                SwingUtilities.invokeLater(() -> modoDeJuego.noQuedanEnemigosVivos());
            }

        }
    }

    public void agregarMovibleColisionante(MovibleColisionante movibleColisionante, int id){
        synchronized(moviblesColisionantes){
            moviblesColisionantes.put(id, movibleColisionante);
        }
    }

    public void agregarEntidad(Entidad entidad, int id){
        synchronized (entidadesActivas) {
            entidadesActivas.put(id, entidad);
            entidad.setObserver(modoDeJuego.registrarEntidad(entidad));
        }
         // chequear si hace falta el setObserver (creo que lo llama grafica ya)
    }

    public void agregarReloj(){
        hiloTiempo.setObserverTiempo(modoDeJuego.registrarReloj(this));
    }

    public void agregarEnemigo(Enemigo enemigo, int id){
        synchronized (enemigos) {
            enemigos.put(id, enemigo);
        }
    }

    public void agregarEnemigoMatable(Enemigo enemigo, int id){
        synchronized (enemigosMatables) {
            enemigosMatables.put(id, enemigo);
        } 
    }

    public void agregarEntidadPisable(Entidad entidadPisable, int id){
        synchronized (entidadesPisables){
            entidadesPisables.put(id, entidadPisable);
        }
    }

    public void agregarEfectoDetenerEnemigos(EfectoDetenerEnemigos efectoDetenerEnemigos){
        hiloEfectosYPowerUps.agregarEfectoDetenerEnemigos(efectoDetenerEnemigos);
    }

    public void agregarEfectoVelocidad(EfectoVelocidad efectoVelocidad){
        hiloEfectosYPowerUps.agregarEfectoVelocidad(efectoVelocidad);
    }

    public void agregarEfectoMasDanio(EfectoMasDanio efectoMasDanio){
        hiloEfectosYPowerUps.agregarEfectoMasDanio(efectoMasDanio);
    }

    public void agregarPuntaje(int puntaje){
        jugadorActual.sumarPuntaje(puntaje);
    }

    public void eliminarEntidadPisable(Entidad entidadPisable){
        synchronized (entidadesPisables){
            entidadesPisables.remove(entidadPisable.getID());
        }
    }

    public void siguientePiso(){
        pisoActual++;
        if (quedanPisos()){
            cargarSonido("pasarpiso", "src/Assets/audio/audioEfectos/pasarpiso.wav");
            reproducirSonido("pasarpiso", false);

            bro.eliminarse();
            
            destruirHilosCambioDePiso(); 
            cargarPiso(pisoActual);

        } else {
            modoDeJuego.actualizarModoDeJuego('z');
        }
    }

    private void cargarPiso(int indicePiso){
      
        resetearCuentaRegresivaEvento();
        restaurarSistemasPiso();
        
        if (entidadesActivas.isEmpty())  {
            char[][] mapaPisoActual = pisos[indicePiso].getMapa();
            for (int i = 0; i < mapaPisoActual.length; i++){
                for(int j = 0; j < mapaPisoActual[0].length; j++){
                    char entidad = mapaPisoActual[i][j];
                    if (entidad != ' ') {
                        creadorEntidades.createEntity(entidad, j*ConstantesVista.PANEL_ANCHO/mapaPisoActual[0].length, (mapaPisoActual.length-i)*ConstantesVista.PANEL_ALTO/mapaPisoActual.length,'l');
                    }
                }
                    
            }
        }
    }

    private void destruirHilosCambioDePiso(){
        hiloMoviblesColisionantes.pausar();
        hiloEfectosYPowerUps.pausar();
    }

    public Map<Integer, Enemigo> getEnemigos(){
        return enemigos;
    }

    public Map<Integer, Entidad> getEntidades(){
        return entidadesActivas;
    }

    public Map<Integer, Entidad> getEntidadesPisables(){
        return entidadesPisables;
    }

    public CreadorEntidades getCreadorDeEntidad(){
        return creadorEntidades;
    }

    public void spawnearPowerUp(Pair<Integer,Integer> posicion){
        char powerUp = '0';
        if (Math.random()<=ConstantesJuego.PROBABILIDAD_SPAWN_POWERUP){
            switch ((int)(Math.random()*5)) {
                case 0 -> powerUp = ConstantesEntidades.fruta;
                case 1 -> powerUp = ConstantesEntidades.vidaExtra;
                case 2 -> powerUp = ConstantesEntidades.pocionAzul;
                case 3 -> powerUp = ConstantesEntidades.pocionRoja;
                case 4 -> powerUp = ConstantesEntidades.pocionVerde;
            }
        }
        if (powerUp!='0'){
            creadorEntidades.createEntity(powerUp, posicion.getFirst(), posicion.getSecond(), 'l');
        }
    }

    public void chequearColisiones(Entidad colisionante){
        sisColisiones.detectCollisions(entidadesActivas, colisionante);
    }
    
    public void setModoDeJuego(ModoDeJuego modoDeJuego){
        this.modoDeJuego = modoDeJuego;
    }

    public void iniciarNivel(){
        cargarPiso(pisoActual);
        hiloMoviblesColisionantes.start();
        hiloEfectosYPowerUps.start();

        hiloTiempo = new HiloTiempo(this);
        agregarReloj();
        hiloTiempo.start();
    }

    public void setJugadorActual(Jugador jugador){
        jugadorActual = jugador;
    }

    public void setBro(Bro bro){
        this.bro = bro;
        jugadorActual.setBro(bro);
        bro.setCheckpoint(bro.getPosition().clonePair());
    }

    public void dormirEnemigos(){
        hiloMoviblesColisionantes.dormirEnemigos();
    }

    public void despertarEnemigos(){
        hiloMoviblesColisionantes.despertarEnemigos();
    }

    public void detenerHiloMoviblesColisionantes(){
        hiloMoviblesColisionantes.pausar();
    }

    public void reanudarHiloMoviblesColisionantes(){
        hiloMoviblesColisionantes.reanudar();
    }

    public Map<Integer, MovibleColisionante> getMovibleColisionantes(){
        return moviblesColisionantes;
    }

    public void agregarPowerUp(PowerUp pU){
        hiloEfectosYPowerUps.agregarPowerUp(pU);
    }

    public void eliminarPowerUp(PowerUp pU){
        hiloEfectosYPowerUps.eliminarPowerUp(pU);
    }

    private void restaurarSistemasPiso(){

        if (hiloMoviblesColisionantes.isAlive()) {
            hiloMoviblesColisionantes.reanudar();
        }
        if (hiloEfectosYPowerUps.isAlive()) {
            purgarEfectos();
            hiloEfectosYPowerUps.reanudar();
        }

        for (Entidad entidad : entidadesActivas.values()) {
            entidad.getObserver().eliminarse();
        }

        entidadesActivas.clear(); 
        moviblesColisionantes.clear();
        enemigos.clear();
        enemigosMatables.clear();
        entidadesPisables.clear();

        sisColisiones = new SistemaDeColisiones(this);

        creadorEntidades.resetearSiguienteID();
        eventoPresente = false;

    }

    public void destruirHilos(){
        synchronized(lock){
            hiloMoviblesColisionantes.destruir();
            hiloEfectosYPowerUps.destruir();
            hiloTiempo.destruir();
            lock.notifyAll();
        }  
    }

    public int getNumeroDeNivel(){
        return nroDeNivel;
    }

    public void purgarNoMatables(){
        List<Integer> idsAEliminar = new ArrayList<>();

        for (Integer id : enemigos.keySet()) {
            if (!enemigosMatables.containsKey(id)) {
                idsAEliminar.add(id);
            }
        }

        for (Integer id : idsAEliminar) {
            enemigos.get(id).eliminarse();
            enemigos.remove(id);
            moviblesColisionantes.remove(id);
        }

        resetearCuentaRegresivaEvento();
        eventoPresente = false;
    }

    public void resetearCuentaRegresivaEvento() {
        cuentaRegresivaEvento = modoDeJuego.getCuentaRegresivaEvento();
    }

    public void restarCuentaRegresivaEvento(){
        cuentaRegresivaEvento--;
        if(cuentaRegresivaEvento<=0 && !eventoPresente){
            modoDeJuego.ejecutarEvento();
            eventoPresente = true;
        }
        System.out.println(cuentaRegresivaEvento);
    }

    public void purgarEfectos(){ hiloEfectosYPowerUps.purgarEfectos(); }

    public int getTiempoTranscurrido(){ return (int) hiloTiempo.getSegundos(); }

    public boolean quedanPisos(){ return pisoActual < pisos.length; }

    public ModoDeJuego getModoDeJuego(){ return modoDeJuego; } //porque se me canta y porque lo necesito para el observer

    public void reproducirSonido(String nombreSonido, boolean enBucle){
        modoDeJuego.reproducirSonido(nombreSonido, enBucle);
    }

    public void eliminarSonido(String nombreSonido){
        modoDeJuego.eliminarSonido(nombreSonido);
    }
    
    public void cargarSonido(String nombreSonido, String ruta){
        modoDeJuego.cargarSonido(nombreSonido, ruta);
    }

    public void setEventoPresente(boolean eventoPresente){
        this.eventoPresente = eventoPresente;
    }

    public boolean puedeSaltar(Entidad entidad){
        return sisColisiones.puedeSaltar(entidad);
    }

    public boolean puedeBajar(Entidad entidad){
        return sisColisiones.puedeBajar(entidad);
    }
    
    public ObserverEfectos getObserverEfectoAzul(){
        return modoDeJuego.getObserverEfectoAzul();
    }
    
    public ObserverEfectos getObserverEfectoVerde(){
        return modoDeJuego.getObserverEfectoVerde();
    }

    public ObserverEfectos getObserverEfectoRojo(){
        return modoDeJuego.getObserverEfectoRojo();
    }

    public int getNroPisoActual(){
        return pisoActual+1;
    }
}
