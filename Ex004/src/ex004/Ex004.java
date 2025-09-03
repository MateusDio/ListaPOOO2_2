
package ex004;

import java.util.Scanner;


public class Ex004 {

   
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        
        System.out.print("Digite uma palavra: ");
        String palavra = sc.nextLine();
        String invertida = new StringBuilder(palavra.trim()).reverse().toString();

        if(palavra.equals(invertida)){
            System.out.println("É um palíndromo!");
        
        }else{
            System.out.println("Não é um palíndromo!");
        }
  
        
    }
    
}
