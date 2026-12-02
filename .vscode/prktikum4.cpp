#include <iostream>

using namespace std;

int main(int argc, char** argv){
    cout<<"Sequential Search"<<endl
        <<"================="<<endl;
    int data[10]={34,5,67,12,9,23,44,66,21,20};
    int cari, index = 0;

    cout<<"Masukkan data yang ingin dicari: ";
    cin>>cari;

    for(int i=0; i<10; i++){
        if(data[i]==cari){
            index=1;
        }
    }

    if(index == 1){
        cout<<"Data ditemukan!! "<<index<<endl;
    }else{
        cout<<"Data tidak ditemukan"<<endl;
    }


    return 0;
}
