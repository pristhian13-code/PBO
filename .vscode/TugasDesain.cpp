#include <iostream>
#include <string>
#include <vector>
using namespace std;

struct Bahan {
    string nama;
    int stok;
    string satuan;
};

int main() {
    vector<Bahan> inventori;
    Bahan b;
    int jumlah;

    cout << "Berapa jenis bahan yang mau dicatat? ";
    cin >> jumlah;

    for (int i = 0; i < jumlah; i++) {
        cout << "\nBahan ke-" << i + 1 << endl;
        cout << "Nama bahan  : ";
        cin >> b.nama;
        cout << "Jumlah stok : ";
        cin >> b.stok;
        cout << "Satuan      : ";
        cin >> b.satuan;
        inventori.push_back(b);
    }

    cout << "\n===== DATA INVENTORI =====" << endl;
    cout << "No\tNama\t\tStok\tSatuan" << endl;
    for (int i = 0; i < inventori.size(); i++) {
        cout << i + 1 << "\t" << inventori[i].nama << "\t\t"
             << inventori[i].stok << "\t" << inventori[i].satuan << endl;
    }

    return 0;
}
