import java.util.Scanner;

public class PERT3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Kode hari: 0=Minggu, 1=Senin, 2=Selasa, 3=Rabu, 4=Kamis, 5=Jumat, 6=Sabtu");
        System.out.print("Masukkan kode hari : ");
        int kode = sc.nextInt();

        if (kode == 0) {
            System.out.println("Hari : Minggu");
        } else if (kode == 1) {
            System.out.println("Hari : Senin");
        } else if (kode == 2) {
            System.out.println("Hari : Selasa");
        } else if (kode == 3) {
            System.out.println("Hari : Rabu");
        } else if (kode == 4) {
            System.out.println("Hari : Kamis");
        } else if (kode == 5) {
            System.out.println("Hari : Jumat");
        } else if (kode == 6) {
            System.out.println("Hari : Sabtu");
        } else {
            System.out.println("Kode hari tidak valid (harus 0-6)");
        }

        sc.close();
    }
}