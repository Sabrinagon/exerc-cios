package br.com.poli.exer05;
import java.util.Scanner;

public class Main {

   public static void main(String[] args) {
    Scanner entrada  = new Scanner( System.in);   
    double num;
    System.out.println("digite um numero :");
    num=entrada.nextDouble();

    if (num < 20 ) {
        System.out.println("seu numero é menor que 20");
    }else{
       if (num==20) {
        System.out.println("seu numero é igual a 20");
        
       }else{
        System.out.println("seu numero é maior que 20");
       }
    }
    entrada.close();
   } 
}
