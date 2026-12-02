import java.util.Scanner;

public class praktikum {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jari-jari : ");
        double jari = input.nextDouble();

        System.out.print("Masukkan Tinggi : ");
        double tinggi = input.nextDouble();

        double volume = Math.PI * Math.pow(jari, 2) * tinggi ;

        System.out.println("Volume Tabung : " + volume);

        input.close();
    }
}