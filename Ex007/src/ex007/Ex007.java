package ex007;

import java.util.Scanner;

public class Ex007 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu email: ");
        String email = sc.nextLine().trim();

        
        String[] partes = email.split("@");
        if (partes.length == 2) {
            String dominio = partes[1];
            System.out.println("O domínio do email é: " + dominio);
        } else {
            System.out.println("Email inválido!");
        }
    }

}
