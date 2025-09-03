
package nuevojuego;
import java.util.Scanner;
import java.util.Random;

public class NuevoJuego {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Random random = new Random();
        
        int numeroSecreto = random.nextInt(1000)+1;
        int intento;
        boolean adivinado = false;
        
        System.out.println("Adivina un numero entre 1 y 1000");
        
        for (int i = 1; i<=10; i++){
            System.out.println("Ingresa tu numero: ");
            intento = entrada.nextInt();
            if (numeroSecreto > intento){
                System.out.println("El numero secreto es mayor");
            }
            else if (numeroSecreto < intento){
                System.out.println("El numero secreto es menor");
            }
            else if (numeroSecreto == intento){
                System.out.println("Adivinaste tu numero en: "+i+" intentos");
                adivinado = true;
                break;
            }
        }
        if (!adivinado){
            System.out.println("Perdiste, tu numero era: "+numeroSecreto);
        }
        else {
            System.out.println("Ganaste sos la kbra");
        }
    }
    
}
