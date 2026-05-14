package br.com.poli.exer08;
import java.util.Scanner;
public class Main {
   public static void main(String[] args) {
    Scanner entrada  = new Scanner( System.in);   
    Double vol,raio,altura;

    System.out.println("digite o valor da altura : ");
    altura=entrada.nextDouble();
    System.out.println("digite o valor do raio : ");
    raio=entrada.nextDouble();
    vol= (3.14*(raio*raio)*altura);
    System.out.println("o valor do volume da lata é :" +vol);
    entrada.close();
   }
}
