package br.com.poli.exer02;
import java.util.Scanner;

public class Main {
/*
        faça um algoritimo ler 3 notas de um aluno e calcule a media aritmetica no final.
*/
public static void main(String[] args) {
     Scanner entrada = new Scanner( System.in);
    double nota1,nota2,nota3,media;
    System.out.println("digite sua primeira nota");
    nota1 = entrada.nextDouble();
    System.out.println("digite sua segunda nota");
    nota2 = entrada.nextDouble();
    System.out.println("digite sua terceira nota");
    nota3 = entrada.nextDouble();
    media = (nota1*2 + nota2*3 + nota3*5)/10;
    System.out.println("o valor da sua media é :" +media );
      entrada.close();
}
}
 