
package ex008;

import java.util.Scanner;


public class Ex008 {

    
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu numero do catão: ");
        String num = sc.nextLine();
        
        if(num.length() <= 19){
            System.out.println("Seu número é : " + num.substring(13));
        
        
        } 
                

       
      
    }
    
}
