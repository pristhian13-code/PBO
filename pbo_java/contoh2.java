
import java.util.Scanner;

public class contoh2{
    public static void main (String[] args){
        Scanner rnt = new Scanner(System.in);
        //data mobil 1
        String MerkMobil1 = "Toyota";
        String NamaMobil1= "Avanza";
        double harga1 =  300000;
        boolean sedia1 = true;

        //data mobil 2
        String MerkMobil2 = "Honda";
        String NamaMobil2 = "Brio";
        double harga2 =  200000;
        boolean sedia2 = true;


        System.out.println("       RENTAL MOBIL     ");
        System.out.println("========================");
        System.out.println("1. Daftar Mobil ");
        System.out.println("2. Sewa Mobil ");
        System.out.println("3. Keluar");
        System.out.print("Pilih menu : ");
        int menu = rnt.nextInt();

        switch(menu){
            case 1 :
                System.out.println("       DAFTAR MOBIL     ");
                System.out.println("========================");
                System.out.println("1. Merk Mobil   : "+ MerkMobil1);
                System.out.println("2. Nama Mobil   : "+ NamaMobil1);
                System.out.println("3. Harga Sewa   : "+ harga1);

                if(sedia1){
                    System.out.println("Status : Tersedia!!");
                }else{
                    System.out.println("Status : Disewa!!");
                }
                System.out.println("------------------------");
                System.out.println("1. Merk Mobil   : "+ MerkMobil2);
                System.out.println("2. Nama Mobil   : "+ NamaMobil2);
                System.out.println("3. Harga Sewa   : "+ harga2);

                if(sedia2){
                    System.out.println("Status : Tersedia!!");
                }else{
                    System.out.println("Status : Disewa!!");
                }
                break;
            case 2 :
                System.out.println("        DATA RENTAL MOBIL       ");
                System.out.println("================================");
                System.out.println("1. Toyota Avanza");
                System.out.println("2. Honda Brio");
                System.out.print("Mobil yang ingin di sewa : ");
                int rental = rnt.nextInt();

                if(rental == 1){
                    System.out.println("DETAIL RENTAL");
                    System.out.println("Merk Mobil : "+MerkMobil1);
                    System.out.println("Nama Mobil : "+NamaMobil1);
                    System.out.println("Harga Sewa : "+harga1+"/hari");
                    System.out.print("Lama Penyewaan : ");
                    int sewa = rnt.nextInt();
                    System.out.println("Total harga rental : "+(sewa*harga1));

                    sedia1 = false;
                }
                else{
                    System.out.println("DETAIL RENTAL");
                    System.out.println("Merk Mobil : "+MerkMobil2);
                    System.out.println("Nama Mobil : "+NamaMobil2);
                    System.out.println("Harga Sewa : "+harga2+"/hari");
                    System.out.print("Lama Penyewaan : ");
                    int sewa = rnt.nextInt();
                    System.out.println("Total harga rental : "+(sewa*harga2));

                    sedia2 = false;
                }

        }
        rnt.close();
    }

    
}