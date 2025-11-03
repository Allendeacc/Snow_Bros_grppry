package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;
import Grafica.ConstantesVista;
import Visitor.MovibleColisionante;

public class EstadoEnemigoCaminando extends EstadoEnemigo{
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*2; //Simula 2 segundos 

    public EstadoEnemigoCaminando(Enemigo enemigo){
        super(enemigo);
    }

    public void accionar(){
        contadorAcciones++;
        if(contadorAcciones==1){
            enemigo.elegirDireccion();// definir direccion
        }
        else{
            if (contadorAcciones <= INTERVALO_CAMBIO_ESTADO && enemigo.getTocandoPiso() && !enemigo.getEstadoInterrumpido()) {
                enemigo.moverse();
            }
            else{
                enemigo.actualizarEstado();
            }
        }
        
    }

    public String getClaveState() {
        return "walking";
    }
}

// package States.EstadoEnemigos;

// import java.util.random.RandomGenerator;

// import Entidades.Enemigos.Enemigo;
// import Visitor.MovibleColisionante;

// public class EstadoEnemigoCaminando extends EstadoEnemigo{
//     private int contadorAcciones;
//     private static final int INTERVALO_CAMBIO_DIR = 90; 
//     private char aplicoMovimientoEnY;

//     public EstadoEnemigoCaminando(Enemigo enemigo){
//         super(enemigo);
//     }

//     public void accionar(){
//         contadorAcciones++;
//         //Lógica para cambiar de dirección cada INTERVALO_CAMBIO_DIR ticks
//         if (contadorAcciones <= INTERVALO_CAMBIO_DIR ) {
//             enemigo.moverse();

//         }
//         else{
//             enemigo.actualizarEstado();
//         }

//         //el esta condicion es el corte de estados
//         //     contadorAcciones = 0;  
//         //     int numeroRandom = RandomGenerator.getDefault().nextInt(4); // 0,1,2,3
//         //     //ver como hacer lo del estado estatico con wait para decidir 
//         //     System.out.println(numeroRandom);
//         //     switch(numeroRandom) {
//         //         case 0: 
//         //             enemigo.setDireccion('r');
//         //             aplicoMovimientoEnY= 'u';
//         //             break;
//         //         case 1: 
//         //             enemigo.setDireccion('l'); 
//         //             aplicoMovimientoEnY= 'u';
//         //             break;
//         //         case 2: 
//         //             enemigo.setDireccion('r'); 
//         //             aplicoMovimientoEnY= 'd';
//         //             break;
//         //         case 3:    
//         //             enemigo.setDireccion('l'); 
//         //             aplicoMovimientoEnY= 'd';
//         //             break;
//         //     }
//         // }

//         // switch (enemigo.getDireccion()) {
//         //     case 'r':
//         //         enemigo.moverseDere();
//         //         System.out.println("lleguemoviz");
//         //         break;
//         //     case 'l':
//         //         enemigo.moverseIzq();
//         //         System.out.println("lleguemovdere");
//         //         break;

//         // }

//         // switch (aplicoMovimientoEnY) {
//         //     case 'u':
//         //         enemigo.moverseArriba();
//         //         break;
//         //     case 'd':
//         //         enemigo.moverseAbajo();
//         //         break;
//         // }
//     }

//     public String getClaveState() {
//         return "walking";
//     }
// }

