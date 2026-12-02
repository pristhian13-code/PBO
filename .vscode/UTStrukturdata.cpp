#include <iostream>
#include <string>
#include <cctype>

using namespace std;

int main()
{
    string teks, katakunci;
    string listvokal = "", listkonsonan = "";
    int jumlahvokal = 0, jumlahkonsonan = 0;
    bool statusini = false;

    cout << "Input : ";
    getline(cin, teks);

    for (int i = 0; i < teks.length(); i++)
    {
        char hurufasli = teks[i];
        char hurufkecil = tolower(hurufasli);

        if (hurufkecil >= 'a' && hurufkecil <= 'z')
        {
            switch (hurufkecil)
            {
                case 'a': case 'e': case 'i': case 'o': case 'u':
                    jumlahvokal++;
                    listvokal = listvokal + hurufasli + " ";
                    break;
                default:
                    jumlahkonsonan++;
                    listkonsonan = listkonsonan + hurufasli + " ";
                    break;
            }
        }
    }

    cout << "Vokal = " << jumlahvokal << " = " << listvokal << endl;
    cout << "Konsonan = " << jumlahkonsonan << " = " << listkonsonan << endl;

    cout << "\nMasukkan data yang akan Anda cari: ";
    getline(cin, katakunci);

    if (katakunci.length() == 0)
    {
        cout << "Data tidak ada..." << endl;
        return 0;
    }

    if (katakunci.length() <= teks.length())
    {
        int batasloop = teks.length() - katakunci.length();
        
        for (int i = 0; i <= batasloop; i++)
        {
            bool itu = true;

            for (int j = 0; j < katakunci.length(); j++)
            {
                char karakterteks = tolower(teks[i + j]);
                char karaktercari = tolower(katakunci[j]);

                if (karakterteks != karaktercari)
                {
                    itu = false;
                    break; 
                }
            }

            if (itu)
            {
                statusini = true;
                break; 
            }
        }
    }

    if (statusini)
    {
        cout << "Datanya ada.." << endl;
    }
    else
    {
        cout << "Datanya tidak ada.." << endl;
    }

    return 0;
}