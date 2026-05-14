package br.com.poli.exer04;
import java.util.Scanner;

public class Main {
public static void main(String[] args) {
   Scanner entrada  = new Scanner( System.in);   
 double salario,prestacao;
 System.out.println("digite o valor do seu salario:");
 salario=entrada.nextDouble();
 System.err.println("informe o valor da prestação: ");
prestacao=entrada.nextDouble();
if (prestacao > (salario*0.2))  {
  System.out.println("emprestimo não pode ser concedido");
} else {
 System.out.println("emprestimo pode ser concedido");
}


entrada.close();    
}
}
