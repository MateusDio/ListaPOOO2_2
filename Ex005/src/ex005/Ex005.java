
package ex005;

import java.util.Scanner;


public class Ex005 {

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite uma frase: ");
        String frase = sc.nextLine().trim();

       
        String[] palavras = frase.split("\\s+"); 

        int quantidade = palavras.length;

        System.out.println("A frase possui " + quantidade + " palavra(s).");
    }
    
}
