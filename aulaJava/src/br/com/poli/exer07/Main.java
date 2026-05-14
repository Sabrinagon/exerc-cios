package br.com.poli.exer07;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner entrada  = new Scanner( System.in);   
         Double ms,km;
         System.out.println(" digite o valor da velocidade em m/s :");
         ms=entrada.nextDouble();
         km=ms*3.6;
         System.out.println("o valor em km/h é :"+km);
         entrada.close();
    }
}
