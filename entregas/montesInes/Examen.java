import java.util.Scanner;


public class Examen {
    public static void main(String[] args) {

        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };

        int filas = 15;
        int columnas = 30;
        int materialesTotales= 450;

        int filaCursor = 7;
        int columnaCursor = 15;

        int [][] mundo = {filas},{columnas};

        string cursor;


        boolean estaJugando = true;

        do { 
            
       
        for (int i =0; i< materiales.length; i++){

            System.out.println("Opciones"+  i + materiales[i]);
        }

        System.out.println("Elige un material del 0-3");
        int eleccionMaterial= scanner.nextInt();


        System.out.println("WASD Mover, 0-3 materiales, E poner, Q salir");
        for (int i=0; i<mundo[filas].lenght;i++){
            
            for (int i=0; i<mundo[filas[columnas].lenght;i++]){


            }
            System.out.println("");

        }





        } while (estaJugando);

        limpiarPantalla();


    }

    Static void imprimir ( mundo, mosaico,materiales){


    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
