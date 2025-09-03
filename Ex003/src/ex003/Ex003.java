
package ex003;

import java.util.Scanner;


public class Ex003 {

    
     
    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);

        
        System.out.print("Digite uma palavra: ");
        String palavra = sc.nextLine();

        
  
        System.out.println(new StringBuilder(palavra.trim()).reverse());
    }
    
}
