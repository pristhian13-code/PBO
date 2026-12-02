import java.util.Scanner;

public class livecod {
    static double hargaweekend(double harga, int kode){
        if (kode == 0 || kode == 6){
            return harga + 10000;
        }else{
            return harga;
        }
    }

    static double diskon(double total) {
        double persen;
        if(total >= 250000){
            persen = 0.13;
        }else if (total >= 150000){
            persen = 0.07;
        } else {
            persen = 0;
        }
        return total * persen;
    }

    static String namahari(int kode) {
        if(kode == 0){
            return ("Minggu");
        }else if(kode == 1){
            return ("Senin");
        }else if(kode == 2){
            return ("Selasa");
        }else if(kode == 3){
            return ("Rabu");
        }else if(kode == 4){
            return ("Kamis");
        }else if(kode == 5){
            return ("Jumat");
        }else if(kode == 6){
            return ("Sabtu");
        }else{
            return ("kode hari yang kamu jalanin salah, pilih 0 - 6");
        }
    }

    public static void main(String[] args){
        Scanner put = new Scanner(System.in);

        String film1 = "upin & ipin pulau pulu-pulu";
        double harga1 = 56000;
        int sisa1 = 30;

        String film2 = "upin & ipin meet & great opet";
        double harga2 = 65000;
        int sisa2 = 32;

        System.out.println("       CGV BIOSKOP       ");
        System.out.println("1. Daftar Penayangan Film");
        System.out.println("2. Pemesanan Tiket Bioskop");
        System.out.println("3. Keluar Sistem");
        System.out.println("Pilih menu : ");
        int pil = put.nextInt();

        switch(pil){
            case 1 : 
                System.out.println("       DAFTAR PENAYANGAN FILM       "); 
                System.out.println("1. Film        : " + film1  );
                System.out.println("   Harga Tiket : " + harga1 );
                System.out.println("   Sisa Kursi  : " + sisa1  );
                System.out.println("2. Film        : " + film2  );
                System.out.println("   Harga Tiket : " + harga2 );
                System.out.println("   Sisa Kursi  : " + sisa2  );
                break;

            case 2 : 
                System.out.println(" FILM YANG TERSEDIA " );
                System.out.println("1. " + film1 );
                System.out.println("2. " + film2 );
                System.out.print("Film yang dipilih: " );
                int pilih = put.nextInt();

                System.out.print("Atas Nama :  " );
                String nama = put.next();
                System.out.print("Booking dihari : " );
                int hari = put.nextInt();
                System.out.print("Jumlah Tiket : " );
                int jumlah = put.nextInt();

                String film;
                double harga;
                int sisa;
                if (pilih == 1){
                    film = film1;
                    harga = harga1;
                        sisa = sisa1;
                } else{
                    film = film2;
                    harga = harga2;
                    sisa = sisa2;
                }

                if(jumlah > sisa){
                System.out.println("Mohon maaf kursi sudah penuh. tersisa :" + sisa );
                }else {
                    double hargahari = hargaweekend(harga, hari);
                    double total = hargahari * jumlah;
                    double diskon = diskon(total);
                    double bayar = total - diskon;

                    System.out.println("====================================" );
                    System.out.println("Nama   : " + nama );
                    System.out.println("Film   : " + film);
                    System.out.println("hari   : " + namahari(hari));
                    System.out.println("Jumlah : " + jumlah + " Tiket");
                    System.out.printf("Total   : Rp %.0f%n", total);
                    System.out.printf("Diskon  : Rp %.0f%n", diskon);
                    System.out.printf("Bayar   : Rp %.0f%n", bayar);
                    System.out.println("====================================" );

                }
                break;

            case 3 :
                System.out.println("Anda keluar program, Terimakasih sudah mengunjung" );
                break;

            default :
                System.out.println("Menu yang anda pilih tidak valid");
        }
        put.close();

    }
}