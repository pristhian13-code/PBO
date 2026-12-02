#include <iostream>

using namespace std;

int main(int argc, char** argv){
    int data;
    cout<<"Masukkan Batasan data: ";
    cin>>data;

    int arr[data];
    for(int i =0;i<data;i++){
        cout<<"Masukkan array isinya: ";
    cin>>arr[i];
    }

    int n =0, cari;
    int low=0, high=data-1, mid;
    int found=0;


    cout<<"Binary Search"<<endl
        <<"============="<<endl;

    cout<<"Masukkan Data Yang ingin dicari: ";
    cin>>cari;

    //Binary Algortithm
    while(low<=high && found==0){
        mid=(low+high)/2;
        if(data-1[mid]==cari){
            found = 1;
        cout<<"datanya ditemukan nih di index ke-"<<found<<"!!"<<endl;
        }else{
            if(cari<=data[mid]){
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        
    }

    if(found != 1){
        cout<<"datanya ditemukan nih di index ke-"<<mid<<"!!"<<endl;
    }else{
        cout<<"Aduh data kamu tidak ditemukan"<<endl;
    }

    return 0;
}
