package br.com.poli.exer16;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
         Scanner entrada  = new Scanner( System.in); 
        double km, preco,kml,l,custo;
        System.out.println("digite a distancia da viajem :");
        km=entrada.nextDouble();
        System.out.println("digite o valor do consumo do carro :");
        kml=entrada.nextDouble();
        System.out.println("digite o preço por litro da gasolina :");
        preco=entrada.nextDouble();
        l = km/kml;
        custo = l*preco;
        System.out.println(" a viajem gastará,em litros :" +l );
        System.out.println("o custo total da viajem será : " +custo);
        entrada.close();






  
}
}
