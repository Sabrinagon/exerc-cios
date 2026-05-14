package br.com.poli.exer17;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner entrada  = new Scanner( System.in);
        int a1pa,r,npa,nt,a1pg,q,npg;
        double ntpg;
        System.out.println("digite o valor do primeiro termo da pa : ");
        a1pa = entrada.nextInt();
        System.out.println("digite o valor da razão : ");
        r = entrada.nextInt();
        System.out.println("digite a posição do número : ");
        npa = entrada.nextInt();
        nt = (a1pa+ (npa-1)*r);
        System.out.println("o valor do numero é : " +nt);
        System.out.println("digite o valor do primeiro termo da pg :");
        a1pg = entrada.nextInt();
        System.out.println("digite o valor da razão da pg :");
        q = entrada.nextInt();
        System.out.println("digite a posição do numero: ");
        npg = entrada.nextInt();
        ntpg =  a1pg*Math.pow (q,(npg-1));
        System.out.println(" o valor do numero é : " +ntpg);

entrada.close();

    }
}
