package br.com.poli.exer15;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner entrada  = new Scanner( System.in); 
        double fah,cel;
        System.out.println("digite a temperatura em fahrenheit :"); 
        fah = entrada.nextDouble();
        cel = ((fah - 32) * (5/9));
        System.err.println("o valor da temperatura em celcius é : " +cel);








  entrada.close();      
    }
}
