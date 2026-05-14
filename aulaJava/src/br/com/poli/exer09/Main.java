package br.com.poli.exer09;
import java.util.Scanner;
public class Main {
   public static void main(String[] args) {
    Scanner entrada  = new Scanner( System.in);   
    Double raio,area,peri;
    System.out.println("digite o valor do raio : ");
    raio=entrada.nextDouble();
    area= (3.14*(raio*raio));
    peri=((2*3.14) *raio);
    System.out.println("o valor da area do circulo é :" +area);
    System.out.println("o valor do perímetro do circulo é :" +peri);
    entrada.close();
   }
}
