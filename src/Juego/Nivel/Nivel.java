package Juego.Nivel;

import Efectos.Efecto;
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
import Utilities.Pair;
import Visitor.MovibleColisionante;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Nivel {
    private Bro bro;
    private Piso[] pisos;
    private SistemaDeColisiones sisColisiones;
    private Map<Integer, Entidad> entidadesActivas;
    private Map<Integer, MovibleColisionante> moviblesColisionantes;
    private Map<Integer, Enemigo> enemigos;
    private Map<Integer, Enemigo> enemigosMatables;
    private CreadorEntidades creadorEntidades;
    private HiloMoviblesColisionantes hiloMoviblesColisionantes;
    private HiloEfectosPowerUps hiloEfectosYPowerUps;
    private Jugador jugadorActual;
    private int pisoActual;
    private ModoDeJuego modoDeJuego;
    private int nroDeNivel;

    private HiloTiempo hiloTiempo;
    private int tiempoRestante;
    private int cuentaRegresivaCalabaza;
    private boolean estaCalabazaPresente;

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
            moviblesColisionantes.remove(((Entidad)movibleColisionante).getID());
        }
    }

    public void eliminarEnemigo(Enemigo enemigo){
        // Si tenemos multiples hilos que se ejecutan (movibles y enemigos) para eliminar un enemigo (sin importar que sea el ultimo que lo comunique)
        synchronized(lock){
            enemigos.remove(enemigo.getID());
            enemigosMatables.remove(enemigo.getID());
            lock.notifyAll();
        }
        if(enemigosMatables.isEmpty()){
            
            modoDeJuego.noQuedanEnemigosVivos();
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
        }
        entidad.setObserver(modoDeJuego.registrarEntidad(entidad)); // chequear si hace falta el setObserver (creo que lo llama grafica ya)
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

    public void agregarEfecto(Efecto efecto, Character identificadorEfecto){
        hiloEfectosYPowerUps.agregarEfecto(efecto, identificadorEfecto);
    }

    public void agregarPuntaje(int puntaje){
        jugadorActual.sumarPuntaje(puntaje);
    }

    public void siguientePiso(){
        pisoActual++;
        if (quedanPisos()){
            bro.eliminarse();

            System.out.println("cambiando de piso al piso " + pisoActual);
            
            cargarPiso(pisoActual);
            

            hiloMoviblesColisionantes.start();
            hiloEfectosYPowerUps.start();
        } else {
            modoDeJuego.actualizarModoDeJuego('z');
        }
    }

    private void cargarPiso(int indicePiso){
        if (indicePiso != 0){
            destruirHilosCambioDePiso();    
        }
        
        cuentaRegresivaCalabaza = ConstantesJuego.TIEMPO_HASTA_CALABAZA;
        restaurarSistemasPiso();
        char[][] mapaPisoActual = pisos[indicePiso].getMapa();
        for (int i = 0; i < mapaPisoActual.length; i++){
            for(int j = 0; j < mapaPisoActual[0].length; j++){
                char entidad = mapaPisoActual[i][j];
                if (entidad != ' ') {
                    creadorEntidades.createEntity(entidad, j*ConstantesVista.PANEL_ANCHO/mapaPisoActual[0].length, (mapaPisoActual.length-i)*ConstantesVista.PANEL_ALTO/mapaPisoActual.length,'l');
                }
            }
        }
        modoDeJuego.iniciarHiloJugador(bro);
    }

    private void destruirHilosCambioDePiso(){
        synchronized(lock){
            hiloMoviblesColisionantes.destruir();
            hiloEfectosYPowerUps.destruir();
            modoDeJuego.destruirHiloJugador(); 
            lock.notifyAll();
        }
    }

    public Map<Integer, Enemigo> getEnemigos(){
        return enemigos;
    }

    public Map<Integer, Entidad> getEntidades(){
        return entidadesActivas;
    }

    public CreadorEntidades getCreadorDeEntidad(){
        return creadorEntidades;
    }

    public Pair<Integer, Integer> calcularSpawnDePowerUp(){
        // TODO: armar o bien un algoritmo de spawn random o que lo releve de piso
        int spawnX = 0;
        int spawnY = 0;
        Pair<Integer, Integer> spawn = new Pair<>(spawnX, spawnY);
        return spawn;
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

    public void detenerHiloEnemigos(){
        hiloMoviblesColisionantes.dormirEnemigos();
    }

    public void reanudarHiloEnemigos(){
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

        hiloEfectosYPowerUps = new HiloEfectosPowerUps();
        hiloMoviblesColisionantes = new HiloMoviblesColisionantes(this);

        for (Entidad entidad : entidadesActivas.values()) {
            entidad.getObserver().eliminarse();
        }

        entidadesActivas = new HashMap<>(); 
        moviblesColisionantes = new HashMap<>(); 
        enemigos = new HashMap<>(); 
        enemigosMatables = new HashMap<>(); 

        sisColisiones = new SistemaDeColisiones(this);

        creadorEntidades.resetearSiguienteID();
        estaCalabazaPresente = false;
    }

    public void destruirHilos(){
        synchronized(lock){
            hiloMoviblesColisionantes.destruir();
            hiloEfectosYPowerUps.destruir();
            hiloTiempo.destruir();
            modoDeJuego.destruirHiloJugador(); 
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

        cuentaRegresivaCalabaza = ConstantesJuego.TIEMPO_HASTA_CALABAZA;
        estaCalabazaPresente = false;
    }

    public void restarCuentaRegresivaCalabaza(){
        cuentaRegresivaCalabaza--;
        if(cuentaRegresivaCalabaza<=0 && !estaCalabazaPresente){
            creadorEntidades.createEntity('c', ConstantesVista.PANEL_ANCHO/2, ConstantesVista.PANEL_ALTO, 'l');
            estaCalabazaPresente = true;
        }
    }

    public void purgarEfectos(){ hiloEfectosYPowerUps.purgarEfectos(); }

    public int getTiempoTranscurrido(){ return (int) hiloTiempo.getSegundos(); }

    public boolean quedanPisos(){ return pisoActual < pisos.length-1; }

    public ModoDeJuego getModoDeJuego(){ return modoDeJuego; } //porque se me canta y porque lo necesito para el observer

    public void reproducirSonido(String ruta){
        modoDeJuego.reproducirSonido(ruta);
    }

    public void detenerSonido(){
        modoDeJuego.detenerSonido();
    }
}
