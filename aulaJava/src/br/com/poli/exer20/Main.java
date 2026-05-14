package br.com.poli.exer20;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int prato, sobremessa, bebida, caloriastotais;
        Scanner input = new Scanner(System.in);
        System.out.println("Digite a opção do seu prato, de 1 a 4:");
        prato = input.nextInt();

        switch (prato) {
            case 1:
                System.out.println("Seu prato é vegetariano");
                prato = 180;
                break;
            case 2:
                System.out.println("Seu prato é Peixe");
                prato = 230;
                break;
            case 3:
                System.out.println("Seu prato é Frango");
                prato = 250;
                break;
            case 4:
                System.out.println("Seu prato é carne");
                prato = 350;
                break;
            default:
                System.out.println("Erro!");
                break;
        }

        System.out.println("Digite a opção da sua sobremessa, de 1 a 4:");
        sobremessa = input.nextInt();
        switch(sobremessa) {
            case 1:
                System.out.println("Sua sobremessa é Abacaxi");
                sobremessa = 75;
                break;
            case 2:
                System.out.println("Sua sobremessa é Sorvete Diet");
                sobremessa=110;
                break;
            case 3:
                System.out.println("Sua sobremessa é Mousse Diet");
                sobremessa=170;
                break;
            case 4:
                System.out.println("Sua sobremessa é Mousse Chocolate");
                sobremessa=200;
                break;
            default:
                System.out.println("Erro!");
                break;
        }

        System.out.println("Digite a sua opção de bebida de 1 a 4:");
        bebida=input.nextInt();
        switch (bebida) {
            case 1:
                System.out.println("Sua bebida é chá");
                bebida=20;
                break;
            case 2:
                System.out.println("Sua bebida é Suco de laranja");
                bebida=70;
                break;
            case 3:
                System.out.println("Sua bebida é Suco melão");
                bebida=100;
                break;
            case 4:
                System.out.println("Sua bebida é Refri diet");
                bebida=65;
            default:
                System.out.println("Erro!");
                break;
        }
        caloriastotais=prato+sobremessa+bebida;
        System.out.println("A quantidade de calorias totais é:"+caloriastotais);

        input.close();
    }

}

