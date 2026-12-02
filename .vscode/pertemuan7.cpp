#include <iostream>
using namespace std;

int faktorial(int n) {
    if (n == 0 || n == 1) {
          cout<<n<<" = ";
        return 1;
    } else {
        cout<<n<<" * ";
        
        return n * faktorial(n - 1);
    }
}

int fibonacci(int n) {
    if (n == 0) {
        return 0;
    }if (n == 1) {
        return 1; 
    }
        return fibonacci(n - 1) + fibonacci(n - 2);
}

int jumlaharray(int arr[], int size) {
    if (size == 0) {
        return 0;
    } else {
        return arr[size - 1] + jumlaharray(arr, size - 1);
    }
}

bool palindrome(string str, int left, int right) {
    if(left >= right) {
        return true;
    } if(str[left] != str[right]) {
        return false;
    } return palindrome(str, left + 1, right - 1);
}
         

int main() {
    int pilihan;
    int angka;
    int p;
    int nilai[p];
    int batas = sizeof(nilai)/sizeof(nilai[0]);
    string kata;


    cout<<"pilih fungsi: "<<endl;
    cout<<"1. Faktorial"<<endl; 
    cout<<"2. Fibonacci"<<endl;
    cout<<"3. Jumlah Array"<<endl;
    cout<<"4. Palindrome"<<endl;

    cout<<"masukkan pilihan: "; 
    cin >> pilihan;
    

    switch (pilihan) {
    case 1:
            cout<<"masukkan angka: "; cin >> angka;
            cout<<"Faktorial dari "<<angka<<" adalah: "<<faktorial(angka)<<endl;
            break;
    case 2:
            cout<<"masukkan angka: "; cin >> angka;
            cout <<"Nilai Fibonacci ke- " <<angka<<" adalah " << fibonacci(angka) <<endl;
            break;
    case 3:
            cout<<"Masukkan Batasan array: "; 
            cin >> p; 
            for (int i = 0; i < p; i++) {
                cout<<"nilai ke- "<<i+1<<": "; 
                cin >> nilai[i];
            }
            
            cout <<"Total: " << jumlaharray(nilai, p) <<endl;
            break;
    case 4:
            cout << "masukkan kata: ";
            cin >> kata;
            if (palindrome(kata,0, kata.length() - 1)) {
                cout <<kata<<" adalah palindrom." <<endl;
             } else {
                cout <<kata<<" bukan palindrom." <<endl;
         }
            break;
        default:
             cout<<"Pilihan tidak valid."<<endl;
    }(pilihan !=4);

    return 0;
}