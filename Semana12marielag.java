/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana12marielag;
import java.util.Scanner;
/**
 *
 * @author jorge
 */
public class Semana12marielag {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int [][] asientos = new int[3][4];
        System.out.println("ingrese fila ");
        int fila = sc.nextInt();
        System.out.println("ingrese columna ");
        int columna = sc.nextInt();
        System.out.println("sillas ocupadas");
        asientos[fila][columna]= 1;
        for(int i = 1 ; i < 3; i++){ 
        for(int j = 1 ; j < 4; j++){ 
        System.out.print(asientos [i][j] + " ");
        
        
        
        }
        System.out.println();
        
        
        }
    }
    
}

    


