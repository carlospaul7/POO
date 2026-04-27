/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package capturaerror;
import java.util.Scanner;


/**
 *
 * @author _
 */
public class CapturaError {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el numerado:");
        int n1 = sc.nextInt();
        System.out.println("Ingrese el denominador");
        int n2 = sc.nextInt();
        int rpta = n1/n2;
        
        
    }
    
}
