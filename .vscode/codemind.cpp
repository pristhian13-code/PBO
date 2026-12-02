#include <iostream>

using namespace std;

int main(int argc, char const *argv[])
{
    system("cls");
    int nilai;
    string beda;
    int harga;
    cout << "Selamat datang di BAR :)"<<endl;;
    cout << "Enter item (Tebs/Greensand/Bintang): "; cin >> beda;
    cout << "Enter money: "; cin >> nilai;

    if (beda == "Tebs" ) {  
        harga = 56000;
         if ( nilai < harga){
        cout<<"your money not enough"<<endl;
        }  else {
        nilai -= harga;
        cout << "Here your Tebs and your change: " << nilai <<endl;
        }

    } else if (beda == "Greensand") {
        harga = 65000;
         if ( nilai < harga){
        cout<<"your money not enough"<<endl;
        }  else {
        nilai -= harga;
        cout << "Here your Greensand and your change: " << nilai <<endl;
        }

    } else if (beda == "Bintang") {
        harga = 78000;
       
         if ( nilai < harga){
        cout<<"your money not enough"<<endl;
        }  else {
        nilai -= harga;
        cout << "Here your Bintang and your change: " << nilai <<endl;
        }

    } else {
        cout << "pilihan ga ada dilist" << endl;
    }

    return 0;
}