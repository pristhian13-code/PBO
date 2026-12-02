package pbo_java.project_individu;

import java.util.Scanner;

public class Bioskop {

    // Call frame: film = variabel referensi (alamat objek di heap) -> objek asli berubah
    static void kurangiSisa(Film film, int jml) {
        film.setSisa(film.getSisa() - jml);
    }

    // Call frame: kursi = variabel sederhana (salinan nilai) -> aslinya tidak berubah
    static void kurangiKursi(int kursi, int jml) {
        kursi = kursi - jml;
    }

    public static void main(String[] args) {
        Scanner put = new Scanner(System.in);

        // POLYMORPHISM: array bertipe Film, isinya objek dari class anak yang berbeda
        Film[] f = {
            new Film("Upin & Ipin Pulau Pulu-Pulu", 60000, 35),
            new Film("Upin & Ipin Meet & Great With opet", 60000, 40),
            new Premium("Upin & Ipin Meet & Great With opet (Premium)", 70000, 25, 40000),
            new IMAX("Upin & Ipin Meet & Great With opet (IMAX)", 80000, 25, 50000, 28)
        };

        int menu;

        do {
            System.out.println("\n   Selamat Datang di CIGIVAI    ");
            System.out.println("1. Film Yang Sedang Ditayangkan");
            System.out.println("2. Pemesanan Tiket Film");
            System.out.println("3. Keluar");
            System.out.print("Pilih Menu : ");
            menu = put.nextInt();

            switch (menu) {
                case 1:
                    for (int i = 0; i < f.length; i++)
                        System.out.println((i + 1) + ". " + f[i].getJudul()
                                + "\n   Kategori : " + f[i].getKategori() // method override dipanggil
                                + "\n   Rp " + f[i].getHarga()
                                + "\n   Sisa " + f[i].getSisa() + " kursi");
                    System.out.println("Total film tayang : " + Film.getJumlahFilm());
                    break;

                case 2:
                    System.out.print("Film (1-" + f.length + ") : ");
                    int p = put.nextInt() - 1;
                    System.out.print("Nama : ");
                    String nama = put.next();
                    System.out.print("Hari (0=Minggu - 6=Sabtu) : ");
                    int hari = put.nextInt();
                    System.out.print("Jumlah Tiket : ");
                    int jml = put.nextInt();

                    if (p < 0 || p >= f.length || hari < 0 || hari > 6) {
                        System.out.println("Input tidak valid!");
                        break;
                    }
                    if (jml > f[p].getSisa()) {
                        System.out.println("Kursi penuh. Sisa: " + f[p].getSisa());
                        break;
                    }

                    // calling sequence: main -> getTotal -> (super.getTotal) -> hargahari
                    double total = f[p].getTotal(hari, jml);
                    double potongan = Tarif.diskon(total);
                    kurangiSisa(f[p], jml);

                    System.out.println("   Resi Tiket Bioskop   ");
                    System.out.println("Nama   : " + nama);
                    System.out.println("Film   : " + f[p].getJudul());
                    System.out.println("Jenis  : " + f[p].getKategori());
                    System.out.println("Hari   : " + Hari.namahari(hari));
                    System.out.println("Jumlah : " + jml + " Tiket");
                    System.out.printf("Total  : Rp %.0f%n", total);
                    System.out.printf("Diskon : Rp %.0f%n", potongan);
                    System.out.printf("Bayar  : Rp %.0f%n", total - potongan);
                    break;

                case 3:
                    int kursi = f[0].getSisa();
                    kurangiKursi(kursi, 10);
                    System.out.println("Variabel sederhana : kursi = " + kursi + " (tidak berubah)");
                    kurangiSisa(f[0], 10);
                    System.out.println("Variabel referensi : sisa  = " + f[0].getSisa() + " (berubah)");
                    System.out.println("Terimakasih");
                    break;

                default:
                    System.out.println("Pilihan tidak valid");
            }
        } while (menu != 3);

        f = null; // tidak ada referensi lagi -> target garbage collector
        put.close();
    }
}