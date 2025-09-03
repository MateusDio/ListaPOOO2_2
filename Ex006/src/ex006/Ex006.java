
package ex006;

import java.util.Scanner;

public class Ex006 {

    
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome completo: ");
        String nomeCompleto = sc.nextLine().trim().toLowerCase(); 

        String[] palavras = nomeCompleto.split("\\s+"); 
        StringBuilder nomeFormatado = new StringBuilder();

        for (String palavra : palavras) {
            if (palavra.length() > 0) {
               
                nomeFormatado.append(Character.toUpperCase(palavra.charAt(0)))
                             .append(palavra.substring(1))
                             .append(" ");
            }
        }

        System.out.println("Nome formatado: " + nomeFormatado.toString().trim());
    }
    
}
