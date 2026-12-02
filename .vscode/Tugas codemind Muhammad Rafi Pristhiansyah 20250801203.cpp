#include <iostream>

using namespace std;

int main(int argc, char const *argv[])
{
    system("cls");
    int nilai;
    string beda;
    int harga;
    cout << "Selamat datang diSido Muncul :)"<<endl;;
    cout << "Enter item (ciu bogor/intis/kajo): "; cin >> beda;
    cout << "Enter money: "; cin >> nilai;

    if (beda == "ciu bogor" ) {  
        harga = 56000;
         if ( nilai < harga){
        cout<<"your money not enough"<<endl;
        }  else {
        nilai -= harga;
        cout << "Here your Kajo and your change: " << nilai <<endl;
        }

    } else if (beda == "intis") {
        harga = 65000;
         if ( nilai < harga){
        cout<<"your money not enough"<<endl;
        }  else {
        nilai -= harga;
        cout << "Here your Kajo and your change: " << nilai <<endl;
        }

    } else if (beda == "kajo") {
        harga = 78000;
       
         if ( nilai < harga){
        cout<<"your money not enough"<<endl;
        }  else {
        nilai -= harga;
        cout << "Here your Kajo and your change: " << nilai <<endl;
        }

    } else {
        cout << "pilihan ga ada dilist" << endl;
    }

    return 0;
}