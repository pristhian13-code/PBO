#include <iostream>
using namespace std;

void perkalian(int angka1, int angka2){
    cout << "Hasil perkalian: " << angka1 * angka2 << endl;

} 

void gege(int n){
    if (n % 2 == 0)
    {
        cout << "Genap" << endl;
    }
    else
    {
        cout << "Ganjil" << endl;
    }
}

int faktorial(int n) {
    if (n == 0 || n == 1) {
          cout<<n<<" = ";
        return 1;
    } else {
        cout<<n<<" * ";
        
        return n * faktorial(n - 1);
    }
}

int main(){
    int angka, angka1, angka2;
    cout << "Masukkan angka untuk menentukan genap atau ganjil: ";
    cin >> angka;
    gege(angka);
    cout << "Masukkan angka pertama: ";
    cin >> angka1;
    cout << "Masukkan angka kedua: ";
    cin >> angka2;
    perkalian(angka1, angka2);

    cout<<"masukkan angka: "; cin >> angka;
    cout<<"Faktorial dari "<<angka<<" adalah: "<<faktorial(angka)<<endl;

    return 0;
}