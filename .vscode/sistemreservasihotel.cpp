#include <iostream>
using namespace std;

// Struct yang sudah dibersihkan dari int array yang tidak perlu
struct Kamar {
    string nomortelp;
    string namatamu;
    string tanggaltamu;
    string nomor_kamar; // Menggantikan tipe_kamar untuk menyimpan nomor seperti 101, 107
    string jenis_bed;   // Menyimpan teks "Single Bed" atau "Double Bed"
};

string nama_tipe[2] = {"Single Bed", "Double Bed"};

int reservasi_hotel(int jumlah_kamar, int jumlah_tamu) {
    if (jumlah_kamar >= jumlah_tamu) {
        return jumlah_tamu;
    } else {
        return jumlah_kamar;
    }
}

int main() {
    int jumlah_kamar1[5] = {101, 102, 103, 104, 105};
    int jumlah_kamar2[5] = {106, 107, 108, 109, 110};
    int jumlah_tamu;
    int tipe_kamar; 
    
    cout <<"======================================================"<< endl;
    cout <<"     selamat datang di reservasi hotel kami           "<< endl;
    // Menghitung total kamar tersedia
    int total_kamar = (sizeof(jumlah_kamar1)/sizeof(jumlah_kamar1[0])) + (sizeof(jumlah_kamar2)/sizeof(jumlah_kamar2[0]));
    cout << "kamar yang tersedia adalah: " << total_kamar << endl;

    cout <<"Masukkan jumlah kamar yang ingin dipesan untuk menginap: ";
    cin >> jumlah_tamu;
    
    // Membuat array struct sesuai jumlah pesanan
    Kamar kmr[jumlah_tamu];

    // Menampilkan daftar tipe kamar di awal
    for (int i = 0; i < 2; i++) {  
        cout << i + 1 << ". " <<nama_tipe[i] <<endl;
    }

    // Perulangan input tipe kamar
    for (int i = 0; i < jumlah_tamu; i++) { 
        cout << "tipe kamar yang dipilih (1 untuk Single, 2 untuk Double): ";
        cin >> tipe_kamar;
        cout << "Tipe kamar yang tersedia: " <<endl;
        cout << "     Single Bed: 101,102,103,104,105       " <<endl;
        cout << "     Double Bed: 106,107,108,109,110       " <<endl;
        
        cout << "Kamar yang ingin dipesan ke-" << i + 1 << ": ";
        cin >> kmr[i].nomor_kamar;  
        
        // Menentukan jenis bed berdasarkan input tipe_kamar
        if (tipe_kamar == 1) {
            kmr[i].jenis_bed = "Single Bed";
        } else if (tipe_kamar == 2) {
            kmr[i].jenis_bed = "Double Bed";
        } else {
            kmr[i].jenis_bed = "Pilihan tidak ada";
        }

        cout << "Masukkan nama tamu ke-" << i + 1 << ": ";
        cin >> kmr[i].namatamu;
        cout << "Masukkan nomor telepon tamu ke-" << i + 1 << ": ";
        cin >> kmr[i].nomortelp;
        cout << "Masukkan tanggal menginap tamu ke-" << i + 1 << ": ";
        cin >> kmr[i].tanggaltamu;
    }

    cout << "======================================================" <<endl;
    cout << "              DATA RESERVASI PELANGGAN                " <<endl;
    cout << "======================================================" <<endl;
    cout << "Jumlah kamar yang dipesan: " << reservasi_hotel(total_kamar, jumlah_tamu) <<endl;
       
    // Perulangan output data tamu
    for (int i = 0; i < jumlah_tamu; i++) { 
        // Menggunakan kmr[i].jenis_bed agar teks sesuai dengan pilihan masing-masing tamu
        cout <<"------------------------------------------" <<endl;
        cout << "Pelanggan ke-" << jumlah_tamu <<endl;
        cout << "Nomor kamar yg dipilih " << kmr[i].nomor_kamar << " dan tipe kamar " << kmr[i].jenis_bed <<endl;
        cout << "Atas nama: " << kmr[i].namatamu <<endl;
        cout << "Dengan NO: " << kmr[i].nomortelp <<endl;
        cout << "Tanggal Booking: " << kmr[i].tanggaltamu <<endl;
        cout <<"------------------------------------------" <<endl;
    }  

    return 0;
}
