/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trianguloinvertido;
import java.util.Scanner;

public class TrianguloInvertido {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        System.out.print("Ingrese el numero de asteriscos en la primera fila: ");
        int n = scanner.nextInt();
        
        
        for (int i = 0; i < n; i++) {
            
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            
            for (int k = 0; k < n - i; k++) {
                System.out.print("* ");
            }
            
            System.out.println();
        }
        
        scanner.close();
    }
}
