
package ex002;

import java.util.Scanner;


public class Ex002 {

   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Digite uma palavra: ");
        String palavra = sc.nextLine();

        
  
        System.out.println(   palavra.replace("a", "*"));
    }
    
}
