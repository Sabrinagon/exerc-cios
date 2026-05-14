package br.com.poli.exer13;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner entrada  = new Scanner( System.in); 
        int num;
        System.out.println("entre com o valor do numero :");
        num = entrada.nextInt();

        if (num % 2 == 0){
            System.out.println("seu numero é par ");
        }else{
            System.out.println("seu numero é impar");
        }
        entrada.close();
    }
}
