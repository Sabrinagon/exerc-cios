package br.com.poli.exer06;
 import java.util.Scanner;


public class Main {
   public static void main(String[] args) {
     Scanner entrada  = new Scanner( System.in);   
     int xa,xb,ya,yb;
     double dis;
     System.out.println("digite o  valor de A(x,y) :");
     xa = entrada.nextInt();
     ya = entrada.nextInt();
     System.out.println("digite o  valor de B (X,Y):");
     xb = entrada.nextInt();
     yb = entrada.nextInt();

     dis = ((xb-xa)*(xb-xa)) + ( ( yb-ya) * (yb-ya));
     dis= Math.sqrt (dis);
     System.out.println("a distancia entre A e B é :" +dis);

entrada.close();
   } 
}
