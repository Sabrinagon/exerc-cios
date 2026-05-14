package br.com.poli.exer11;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner entrada  = new Scanner( System.in);   
       double horast,desinss,salarb,salarliq,descir;
       String nome="";
       int depen = 0;

    System.out.println("entre com o seu nome :");
    nome= entrada.next();
    System.out.println("entre com o valor das horas trabalhadas :");
    horast = entrada.nextDouble();
    salarb = horast*45.0;
    salarb += depen*150.0;
    desinss = salarb*0.11;
    descir = salarb*0.07;
    salarliq = salarb - desinss - descir;
    System.out.println("funcionario :" +nome);
    System.out.println("salario bruro :R$ "+salarb);
    System.out.println("desconto inss :R$ " +desinss);
    System.out.println("desconto IR : R$ " +descir);
    System.out.println("salario liquido : R$" +salarliq);
 entrada.close();

    }
}
