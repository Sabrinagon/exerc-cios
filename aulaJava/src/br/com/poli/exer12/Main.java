package br.com.poli.exer12;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
   Scanner entrada  = new Scanner( System.in);   
     double salario,desconto;
     System.out.println("entre com o valor do salario :");
    salario=entrada.nextDouble();
    desconto = salario*0.11;

if (desconto>334.29) {

    desconto = 334.29;
}
System.out.println("o valor do desconto é :"+desconto);




entrada.close();

    }
}
