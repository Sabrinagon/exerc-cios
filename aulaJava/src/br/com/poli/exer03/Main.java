package br.com.poli.exer03;
import  java.util.Scanner;
    

public class Main {
  public static void main(String[] args) {
   Scanner entrada  = new Scanner( System.in);
   double  valor, valor2;
   System.out.println("digite um valor: ");
   valor = entrada.nextDouble();
   valor2 = (valor*0.1)+valor;
   System.out.println("seu novo valor é :" +valor2);
    entrada.close();
  }  
}
