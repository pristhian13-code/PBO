#include <iostream>
using namespace std;

struct Node {
    int data;
    Node* left;
    Node* right;

    Node(int value){
        data= value;
        left= NULL;
        right= NULL;
    }

};

Node *root= NULL;

Node *Insert(Node *root, int value){
    if(root == NULL){
        return new Node(value);
    }

    if(value < root->data){
        root->left = Insert(root->left, value);
    }else if(value > root->data){
        root->right = Insert(root->right, value);
    }

    return root;
}

void preOrder(Node *root){
    if (root == NULL)
        return;

    cout<<root->data<<" ";
    preOrder(root->left);
    preOrder(root->right);
}

void inOrder(Node *root){
    if (root == NULL)
        return;

    inOrder(root->left);
    cout<<root->data<<" ";
    inOrder(root->right);
}

void postOrder(Node *root){
    if (root == NULL)
        return;

    postOrder(root->left);
    postOrder(root->right);
    cout<<root->data<<" ";
}

void printTree(Node *root, int space = 0){
    if(root == NULL)
        return;

    space+=8;
    printTree(root->right, space);
    cout<<endl;

    for(int i=8; i<space; i++){
        cout<<" ";
    }

    cout<<root->data<<endl;
    printTree(root->left, space);
}

int main() {
    int jumlah, data;
    int pilihan;
    int menu;
    menu:
    cout<<"============================"<<endl
        <<"             Tree           "<<endl
        <<"============================"<<endl;
    cout<<"1. Masukkan Node"<<endl;
    cout<<"2. Bentuk Visualisasi"<<endl;
    cout<<"3. PreOrder"<<endl;
    cout<<"4. InOrder"<<endl;
    cout<<"5. PostOrder"<<endl;
    cout<<"6. Keluar"<<endl;
    cout<<"Pilihan: "; cin>>pilihan;

    switch(pilihan){
        case 1:
            cout<<"Masukkan Jumlah Node: "; cin>>jumlah;
            goto input;
        input:
            for(int i=1; i<=jumlah; i++){
                cout<<"Inputkan Nilai Node-"<<i<<" : ";
                cin>>data;
                root = Insert(root, data);
            }
            goto menu;
        case 2:
            cout<<"Bentuk Visualisasi Tree: "<<endl;
            printTree(root);
            cout<<endl<<endl;
            goto menu;
        case 3:
            cout<<"PreOrder: "; preOrder(root); cout<<endl;
            goto menu;
        case 4:
            cout<<"InOrder: "; inOrder(root); cout<<endl;
            goto menu;
        case 5:
            cout<<"PostOrder: "; postOrder(root); cout<<endl;   
            goto menu;
        case 6:
            cout<<"Keluar dari program."<<endl;
            break;
        default:
            cout<<"Pilihan tidak valid!"<<endl;
            break;
    }

    
    return 0;
}

