package projecto1;
import java.util.Scanner;
public class Projecto1 {
    
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner (System.in);
        System.out.println("Hola desde JAVA");
        System.out.println("Soy tu primer programa en java");
        
        System.out.print ("Ingresa tu nombre: ");
        String nombre = teclado.next();
        
        System.out.println("tu nombre es: "+ nombre);
    }
    
    
    
    
}
