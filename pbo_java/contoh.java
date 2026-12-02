import java.util.Scanner;

public class B {

    // ===== [Pertemuan 4] FUNCTION VOID: tidak mengembalikan nilai =====
    static void tampilFilm(int no, String judul, double harga, int sisaKursi) {
        System.out.println(no + ". " + judul);
        System.out.println("   Harga Tiket : Rp " + harga);
        System.out.println("   Sisa Kursi  : " + sisaKursi);
    }

    // ===== [BARU] Menampilkan denah kursi ([ ] = kosong, [X] = terisi) =====
    static void tampilKursi(boolean[][] kursi) {
        System.out.println("\n        [ LAYAR ]");
        System.out.println("    1   2   3   4   5");
        for (int i = 0; i < kursi.length; i++) {
            System.out.print((char) ('A' + i) + "  ");
            for (int j = 0; j < kursi[i].length; j++) {
                if (kursi[i][j]) {
                    System.out.print("[X] ");
                } else {
                    System.out.print("[ ] ");
                }
            }
            System.out.println();
        }
        System.out.println("[X] = sudah terisi\n");
    }

    // ===== [BARU] FUNCTION RETURN: menghitung kursi yang masih kosong =====
    static int hitungSisa(boolean[][] kursi) {
        int sisa = 0;
        for (int i = 0; i < kursi.length; i++) {
            for (int j = 0; j < kursi[i].length; j++) {
                if (!kursi[i][j]) {
                    sisa++;
                }
            }
        }
        return sisa;
    }

    // ===== [BARU] Cek kode kursi (contoh: A3) valid dan masih kosong =====
    static boolean kursiValid(boolean[][] kursi, String kode) {
        if (kode.length() != 2) {
            return false;
        }
        int baris = Character.toUpperCase(kode.charAt(0)) - 'A';
        int kolom = kode.charAt(1) - '1';

        if (baris < 0 || baris >= kursi.length) {
            return false;
        }
        if (kolom < 0 || kolom >= kursi[0].length) {
            return false;
        }
        return !kursi[baris][kolom];   // true jika masih kosong
    }

    // ===== [BARU] Menandai kursi sebagai terisi =====
    static void isiKursi(boolean[][] kursi, String kode) {
        int baris = Character.toUpperCase(kode.charAt(0)) - 'A';
        int kolom = kode.charAt(1) - '1';
        kursi[baris][kolom] = true;
    }

    // ===== [Pertemuan 4] FUNCTION RETURN + [Pertemuan 3] IF-ELSE =====
    // Harga akhir pekan (Minggu = 0, Sabtu = 6) lebih mahal Rp 10.000
    static double hargaHari(double harga, int kodeHari) {
        if (kodeHari == 0 || kodeHari == 6) {
            return harga + 10000;
        } else {
            return harga;
        }
    }

    // Diskon bertingkat (3 kondisi)
    static double hitungDiskon(double total) {
        if (total >= 200000) {
            return total * 0.15;
        } else if (total >= 100000) {
            return total * 0.10;
        } else {
            return 0;
        }
    }

    // ===== [Pertemuan 3] SWITCH di dalam function =====
    static String namaHari(int kode) {
        switch (kode) {
            case 0: return "Minggu";
            case 1: return "Senin";
            case 2: return "Selasa";
            case 3: return "Rabu";
            case 4: return "Kamis";
            case 5: return "Jumat";
            case 6: return "Sabtu";
            default: return "Tidak valid";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ===== [Pertemuan 2] VARIABEL & TIPE DATA =====
        String film1 = "Avangers: Secret Wars";
        double harga1 = 45000;

        String film2 = "Avangers: Doomsday";
        double harga2 = 55000;

        // [BARU] Denah kursi tiap film: 2 baris (A,B) x 5 kolom (1-5)
        // false = kosong, true = terisi
        boolean[][] kursi1 = new boolean[2][5];
        boolean[][] kursi2 = new boolean[2][5];

        int menu;

        // [BARU] Menu diulang supaya kursi yang sudah dipesan tetap tersimpan
        do {
            System.out.println("\n      BIOSKOP - PEMESANAN TIKET");
            System.out.println("===================================");
            System.out.println("1. Daftar Film");
            System.out.println("2. Pesan Tiket");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu : ");
            menu = sc.nextInt();

            switch (menu) {
                case 1:
                    System.out.println("\n         DAFTAR FILM");
                    System.out.println("===================================");
                    tampilFilm(1, film1, harga1, hitungSisa(kursi1));
                    tampilFilm(2, film2, harga2, hitungSisa(kursi2));
                    break;

                case 2:
                    System.out.println("\n         PESAN TIKET");
                    System.out.println("===================================");
                    System.out.println("1. " + film1);
                    System.out.println("2. " + film2);
                    System.out.print("Pilih film : ");
                    int pilih = sc.nextInt();

                    if (pilih != 1 && pilih != 2) {
                        System.out.println("Film tidak valid!");
                        break;
                    }

                    System.out.print("Nama pemesan (tanpa spasi) : ");
                    String nama = sc.next();
                    System.out.print("Hari (0=Minggu ... 6=Sabtu) : ");
                    int hari = sc.nextInt();
                    System.out.print("Jumlah tiket : ");
                    int jumlah = sc.nextInt();

                    // Tentukan data film yang dipilih
                    String film;
                    double harga;
                    boolean[][] kursi;
                    if (pilih == 1) {
                        film = film1;
                        harga = harga1;
                        kursi = kursi1;
                    } else {
                        film = film2;
                        harga = harga2;
                        kursi = kursi2;
                    }

                    int sisa = hitungSisa(kursi);

                    // Cek ketersediaan kursi
                    if (jumlah > sisa) {
                        System.out.println("Maaf, kursi tidak cukup. Sisa: " + sisa);
                    } else {
                        // [BARU] Pilih kursi satu per satu
                        String daftarKursi = "";
                        for (int i = 1; i <= jumlah; i++) {
                            tampilKursi(kursi);
                            System.out.print("Pilih kursi ke-" + i + " (contoh A3) : ");
                            String kode = sc.next();

                            // Ulangi sampai kode kursi valid dan masih kosong
                            while (!kursiValid(kursi, kode)) {
                                System.out.print("Kursi tidak valid / sudah terisi. Pilih lagi : ");
                                kode = sc.next();
                            }

                            isiKursi(kursi, kode);
                            if (i > 1) {
                                daftarKursi += ", ";
                            }
                            daftarKursi += kode.toUpperCase();
                        }

                        double hargaSatuan = hargaHari(harga, hari);   // memanggil function
                        double total = hargaSatuan * jumlah;           // ekspresi
                        double diskon = hitungDiskon(total);           // memanggil function
                        double bayar = total - diskon;

                        System.out.println("\n========== TIKET ==========");
                        System.out.println("Nama      : " + nama);
                        System.out.println("Film      : " + film);
                        System.out.println("Hari      : " + namaHari(hari));
                        System.out.println("Kursi     : " + daftarKursi);
                        System.out.println("Jumlah    : " + jumlah + " tiket");
                        System.out.printf("Total     : Rp %.0f%n", total);
                        System.out.printf("Diskon    : Rp %.0f%n", diskon);
                        System.out.printf("Bayar     : Rp %.0f%n", bayar);
                        System.out.println("===========================");
                    }
                    break;

                case 3:
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Menu tidak valid!");
            }
        } while (menu != 3);

        sc.close();
    }
}