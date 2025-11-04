
import java.util.Scanner;

/**
 * Generar un algoritmo que permita calcular y mostrar el costos de una 
 * computadora de escritorio.
 * La misma es comprada por partes; CPU, teclado, pantalla, ratón.
 * @author MARDIEG DIAZ
 * @version 1.0
 */
public class Ejercicio05 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        double cpu, teclado, pantalla, raton, costototal;
        System.out.println("Ingrese el costo del cpu");
        cpu = tcl.nextDouble();
        System.out.println("Ingrese el costo del teclado");
        teclado = tcl.nextDouble();
        System.out.println("Ingrese el costo de la pantalla");
        pantalla = tcl.nextDouble();
        System.out.println("Ingrese el costo del raton");
        raton = tcl.nextDouble();
        
        costototal = (cpu + teclado + pantalla + raton);
        System.out.println("El costo total de la computadora es:" + costototal);
        
        
    }
}
/**
 * run:
Ingrese el costo del cpu
240
Ingrese el costo del teclado
120
Ingrese el costo de la pantalla
540
Ingrese el costo del raton
140
El costo total de la computadora es:1040.0
BUILD SUCCESSFUL (total time: 19 seconds)

 */