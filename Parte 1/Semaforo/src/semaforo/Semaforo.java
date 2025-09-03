/*
Programa que simula los colores del semaforo usando la estructura switch case
 */
package semaforo;
import java.util.Scanner;

public class Semaforo {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Programa que simula un semaforo");
        System.out.println("Ingrese el color");
        String color = entrada.nextLine().toLowerCase();
        
        switch (color) {
            case "rojo":
                System.out.println("Pare !!");
                break;

            case "amarillo":
                System.out.println("Precaucion");
                break;
            
            case "verde":
                System.out.println("Avanzaaa!!!");
            default :
                System.out.println("Color no valido perra");
            
        }
}
    }
    
}
