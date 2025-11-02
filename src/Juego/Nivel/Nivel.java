package Juego.Nivel;

import Efectos.Efecto;
import Entidades.Bro.Bro;
import Entidades.Enemigos.Enemigo;
import Entidades.Entidad;
import Entidades.PowerUps.PowerUp;
import Grafica.ConstantesVista;
import Hilos.HiloEfectosPowerUps;
import Hilos.HiloEnemigos;
import Hilos.HiloMoviblesColisionantes;
import Juego.Jugador;
import Juego.ModosDeJuego.ModoDeJuego;
import Juego.SistemaDeColisiones;
import Utilities.Pair;
import Visitor.MovibleColisionante;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

public class Nivel {

    private Bro bro;
    private Piso[] pisos;
    private Collection<Entidad> entidadesActivas;
    private SistemaDeColisiones sisColisiones;
    private Collection<MovibleColisionante> moviblesColisionantes;
    private Collection<Enemigo> enemigos;
    private Collection<Enemigo> enemigosMatables;
    private CreadorEntidades creadorEntidades;
    private HiloMoviblesColisionantes hiloMoviblesColisionantes;
    private HiloEfectosPowerUps hiloEfectosYPowerUps;
    private Jugador jugadorActual;
    private int pisoActual;
    private ModoDeJuego modoDeJuego;
    private HiloEnemigos hiloEnemigos;
    private int nroDeNivel;

    private final Object lock = new Object();

    public Nivel(Piso[] pisos, CreadorEntidades creadorEntidades, int numeroDeNivel) {
        nroDeNivel = numeroDeNivel;
        pisoActual = 0;
        this.pisos = pisos;
        this.creadorEntidades = creadorEntidades;
        creadorEntidades.setNivel(this);
        entidadesActivas = new LinkedList<>(); //TODO: charlar sobre si implementar con un HashMap + id para tener O(1) en busquedas y eliminaciones
        moviblesColisionantes = new LinkedList<>(); //TODO: charlar sobre si implementar con un HashMap + id para tener O(1) en busquedas y eliminaciones
        enemigos = new LinkedList<>(); //TODO: charlar sobre si implementar con un HashMap + id para tener O(1) en busquedas y eliminaciones
        enemigosMatables = new LinkedList<>(); //TODO: charlar sobre si implementar con un HashMap + id para tener O(1) en busquedas y eliminaciones
    }

    public Bro getBro(){
        return bro;
    }

    public void eliminarEntidad(Entidad entidad) {
        entidadesActivas.remove(entidad);
    }

    public void eliminarMovibleColisionante(MovibleColisionante movibleColisionante){
        moviblesColisionantes.remove(movibleColisionante);
    }

    public void eliminarEnemigo(Enemigo enemigo){
        // Si tenemos multiples hilos que se ejecutan (movibles y enemigos) para eliminar un enemigo (sin importar que sea el ultimo que lo comunique)
        synchronized(lock){
            enemigos.remove(enemigo);
            enemigosMatables.remove(enemigo);
            lock.notifyAll();
        }
        if(enemigos.isEmpty()){
            modoDeJuego.noQuedanEnemigosVivos();
        }
    }

    public void agregarMovibleColisionante(MovibleColisionante movibleColisionante){
        moviblesColisionantes.add(movibleColisionante);
    }

    public void agregarEntidad(Entidad entidad){
        entidadesActivas.add(entidad);
        entidad.setObserver(modoDeJuego.registrarEntidad(entidad));
    }

    public void agregarEnemigo(Enemigo enemigo){
        enemigos.add(enemigo);
        /*if (enemigos.size() == 1){
            renaudarHiloEnemigos();; // si la coleccion poseia 0 elementos (antes añadimos uno) despierta al hilo;
        }*/
    }

    public void agregarEnemigoMatable(Enemigo enemigo){
        enemigosMatables.add(enemigo);
    }

    public void agregarEfecto(Efecto efecto){
        hiloEfectosYPowerUps.agregarEfecto(efecto);
    }

    public void agregarPuntaje(int puntaje){
        jugadorActual.sumarPuntaje(puntaje);
    }

    public void siguientePiso(){
        pisoActual++;
        if (pisoActual < pisos.length){
            bro.eliminarse();

            cargarPiso(pisoActual);

            hiloMoviblesColisionantes.start();
            hiloEfectosYPowerUps.start();
            hiloEnemigos.start();
        } else {
            modoDeJuego.seGano();
        }
    }

    private void cargarPiso(int indicePiso){
        // TODO: restaurarSistemasPiso, reiniciarHiloJugadory destruirHilos solo deberian sucedeer si no es el primer piso
        if (indicePiso != 0){
            destruirHilos();
            modoDeJuego.destruirHiloJugador();     
        }
        restaurarSistemasPiso();
        char[][] mapaPisoActual = pisos[indicePiso].getMapa();
        for (int i = 0; i < mapaPisoActual.length; i++){
            for(int j = 0; j < mapaPisoActual[0].length; j++){
                char entidad = mapaPisoActual[i][j];

                // TODO: acomodar las posiciones teniendo en cuenta que las coordenadas xy representan la esquina superior derecha de su hitbox

                if (entidad != ' ') {
                    creadorEntidades.createEntity(entidad, j*ConstantesVista.PANEL_ANCHO/mapaPisoActual[0].length, (mapaPisoActual.length-i)*ConstantesVista.PANEL_ALTO/mapaPisoActual.length,'l');
                }
            }
        }
        modoDeJuego.iniciarHiloJugador(bro);
        indicePiso++;
    }

    public Collection<Enemigo> getEnemigos(){
        return enemigos;
    }

    public Collection<Entidad> getEntidades(){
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
        cargarPiso(0);
        hiloMoviblesColisionantes.start();
        hiloEfectosYPowerUps.start();
        hiloEnemigos.start();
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
        hiloEnemigos.pausar();
    }

    public void reanudarHiloEnemigos(){
        hiloEnemigos.reanudar();
    }

    public void detenerHiloMoviblesColisionantes(){
        hiloMoviblesColisionantes.pausar();
    }

    public void reanudarHiloMoviblesColisionantes(){
        hiloMoviblesColisionantes.reanudar();
    }

    public Collection<MovibleColisionante> getMovibleColisionantes(){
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
        hiloEnemigos = new HiloEnemigos(this);

        for (Entidad entidad : entidadesActivas) {
            entidad.getObserver().eliminarse();
        }

        entidadesActivas = new LinkedList<>(); 
        moviblesColisionantes = new LinkedList<>(); 
        enemigos = new LinkedList<>(); 
        enemigosMatables = new LinkedList<>(); 

        sisColisiones = new SistemaDeColisiones();
    }

    public void destruirHilos(){
        hiloEnemigos.destruir();
        hiloMoviblesColisionantes.destruir();
        hiloEfectosYPowerUps.destruir();
    }

    public int getNumeroDeNivel(){
        return nroDeNivel;
    }
}
