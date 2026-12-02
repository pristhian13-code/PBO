package pbo.java;

import java.util.Scanner;

public class Bioskop {

      static double hargahari(double harga, int kodeHari) {
        if (kodeHari == 0 || kodeHari == 6) {
            return harga + 10000;
        } else {
            return harga;
        }
    }
    
    static double diskon(double total) {
        double persen;
        if (total >= 250000) {
            persen = 0.15;
        } else if (total >= 150000) {
            persen = 0.05;
        } else {
            persen = 0;
        }
        return total * persen;
    }

    static String namahari(int kode) {
          if (kode == 0) {
            return ("Minggu");
        } else if (kode == 1) {
            return ("Senin");
        } else if (kode == 2) {
            return ("Selasa");
        } else if (kode == 3) {
            return ("Rabu");
        } else if (kode == 4) {
            return ("Kamis");
        } else if (kode == 5) {
            return ("Jumat");
        } else if (kode == 6) {
            return ("Sabtu");
        } else {
            return ("kode hari kamu salah (harus 0-6)");
        }
    }

    public static void main(String[] args) {
        Scanner ini = new Scanner(System.in);

        String film1 = "Avangers : Doomsday";
        double harga1 = 55000;
        int sisa1 = 20;

        String film2 = "Avangers : Secret wars";
        double harga2 = 65000;
        int sisa2 = 20;

        System.out.println("      BIOSKOP - PEMESANAN TIKET");
        System.out.println("===================================");
        System.out.println("1. Daftar Film");
        System.out.println("2. Pesan Tiket");
        System.out.println("3. Keluar");
        System.out.print("Pilih menu : ");
        int menu = ini.nextInt();

        switch (menu) {
            case 1:
                System.out.println("\n         DAFTAR FILM             ");
                System.out.println("===================================");
                System.out.println("1. " + film1);
                System.out.println("   Harga Tiket : Rp " + harga1);
                System.out.println("   Sisa Kursi  : " + sisa1);
                System.out.println("2. " + film2);
                System.out.println("   Harga Tiket : Rp " + harga2);
                System.out.println("   Sisa Kursi  : " + sisa2);
                break;

            case 2:
                System.out.println("\n         PEMESAN TIKET             ");
                System.out.println("1. " + film1);
                System.out.println("2. " + film2);
                System.out.print("Pilih film : ");
                int pilih = ini.nextInt();

                System.out.print("Nama pemesan : ");
                String nama = ini.next();
                System.out.print("Hari (0=Minggu sampai 6=Sabtu) : ");
                int hari = ini.nextInt();
                System.out.print("Jumlah tiket : ");
                int jumlah = ini.nextInt();
                
                String film;
                double harga;
                int sisa;
                if (pilih == 1) {
                    film = film1;
                    harga = harga1;
                    sisa = sisa1;
                } else {
                    film = film2;
                    harga = harga2;
                    sisa = sisa2;
                }

                if (jumlah > sisa) {
                    System.out.println("Maaf, kursi sudah penuh. Sisa: " + sisa);
                    break;
                } else {
                    double hargaHari = hargahari(harga, hari);
                    double total = hargaHari * jumlah;
                    double diskon = diskon(total);
                    double bayar = total - diskon;

                    System.out.println("\n========== TIKET ==========");
                    System.out.println("Nama      : " + nama);
                    System.out.println("Film      : " + film);
                    System.out.println("Hari      : " + namahari(hari)); 
                    System.out.println("Jumlah    : " + jumlah + " tiket");
                    System.out.printf("Total     : Rp %.0f%n", total);
                    System.out.printf("Diskon    : Rp %.0f%n", diskon);
                    System.out.printf("Bayar     : Rp %.0f%n", bayar);    
                    System.out.println("=============================");
                }
                break;

            case 3:
                System.out.println("Kamu keluar dari program. Terima kasih!");
                break;

            default:
                System.out.println("Menu tidak valid!");
        }
        ini.close();
    }
}