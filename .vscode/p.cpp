#include <iostream>
#include <vector>
#include <queue>
#include <string>
#include <iomanip>
using namespace std;


struct Simpul {
    char huruf;
    int bobot;
    int nomor;             
    Simpul *kiri, *kanan;
};

Simpul* buatSimpul(char huruf, int bobot, int nomor,
                   Simpul* kiri = nullptr, Simpul* kanan = nullptr) {
    return new Simpul{huruf, bobot, nomor, kiri, kanan};
}

struct UrutanAntrian {
    bool operator()(const Simpul* a, const Simpul* b) const {
        if (a->bobot != b->bobot) return a->bobot > b->bobot;
        return a->nomor > b->nomor;
    }
};

void telusuri(const Simpul* s, const string& jalur,
              vector<pair<char, string>>& tabel) {
    if (s == nullptr) return;
    if (s->kiri == nullptr && s->kanan == nullptr) {
        tabel.push_back({s->huruf, jalur});
        return;
    }
    telusuri(s->kiri, jalur + "0", tabel);
    telusuri(s->kanan, jalur + "1", tabel);
}

int main() {
    const int jumlah = 4;
    char huruf[jumlah] = {'M', 'N', 'O', 'P'};
    int frek[jumlah]   = {5, 2, 1, 3};

    priority_queue<Simpul*, vector<Simpul*>, UrutanAntrian> antrian;
    int nomor = 0;
    for (int i = 0; i < jumlah; i++)
        antrian.push(buatSimpul(huruf[i], frek[i], nomor++));

    cout << "PROSES PENGGABUNGAN NODE" << endl;
    int langkah = 1;
    while (antrian.size() > 1) {
        Simpul* a = antrian.top(); antrian.pop();
        Simpul* b = antrian.top(); antrian.pop();
        Simpul* gabung = buatSimpul('*', a->bobot + b->bobot, nomor++, a, b);
        cout << "Langkah " << langkah++ << ": " << a->bobot << " + "
             << b->bobot << " = " << gabung->bobot << endl;
        antrian.push(gabung);
    }
    Simpul* akar = antrian.top();

    vector<pair<char, string>> tabel;
    telusuri(akar, "", tabel);

    cout << "\nHUFFMAN CODING" << endl;
    cout << left << setw(12) << "Karakter" << setw(12) << "Frekuensi"
         << setw(10) << "Kode" << "Bit" << endl;

    int totalBit = 0;
    for (auto& baris : tabel) {
        int f = 0;
        for (int i = 0; i < jumlah; i++)
            if (huruf[i] == baris.first) f = frek[i];
        int bit = f * baris.second.size();
        totalBit += bit;
        cout << left << setw(12) << baris.first << setw(12) << f
             << setw(10) << baris.second << bit << endl;
    }

    cout << "\nTotal bit setelah kompresi = " << totalBit << " bit" << endl;
    return 0;
}