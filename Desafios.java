
package com.mycompany.desafios;
import java.util.Scanner;


public class Desafios {
    public static void main (String[] args){
        Scanner teclado = new Scanner(System.in);

        double notaA = teclado.nextInt();
        double notaB = teclado.nextInt();
        double notaC = teclado.nextInt();
        double notaD = teclado.nextInt();
        
        double media = (notaA+notaB+notaC+notaD)/4;
        
        if(media >=7){
            System.out.println("Aprovado!");            
        }else if(media >=5){
            System.out.println("De Recuperacao!");            
        }else{
            System.out.println("Reprovado!");
        }
        
    }
}
