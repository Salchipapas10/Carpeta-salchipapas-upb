/*
Hacer un programa en JAVA que calcule las propinas en un restaurante de la siguiente
manera: debe salir en la pantalla el total de la cuenta a pagar y el valor de la propima si desea incluirla

debe entregar el valor a pagar con y sin propina
 */
package propinas;
import java.util.Scanner;

public class Propinas {

    public static void main(String[] args) {
        System.out.println("PROGRAMA QUE CALCULA EL VALOR DE LA PROPINA");
        System.out.println("Ingrese el valor de la cuenta: ");
        
        Scanner pepito = new Scanner(System.in);
        
        int cuenta = pepito.nextInt();
        double total = 0;
        double propina = 0;
        
        total = cuenta + (cuenta * 0.19);
        propina = cuenta * 0.1;
        System.out.println("Su cuenta es: $" + cuenta);
        System.out.println("El total con el IVA es: $" + total);
        System.out.println("Total con IVA y Propina es: $" + (total + propina));
        
    }
    
}
