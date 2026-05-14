package br.com.poli.exer10;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
     Scanner entrada  = new Scanner( System.in);   
     int num,suc;
     System.out.println("digite um número :");  
     num=entrada.nextInt();
     suc=num+1;
     System.out.println("o sucessor deste número é : "+suc);
     entrada.close();
    }
}
