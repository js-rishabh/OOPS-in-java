#include<bits/stdc++.h>
using namespace std;

int main(){
    int n, m;
    cout<<"enter the value of m and n"<<endl;
    cin>>m;
    cin>>n;

    int arr[m][n];

    for(int i = 0; i<m;i++){
        for(int j =0; j<n; j++){
            int val;
            cin>>val;
            arr[i][j] = val;
        }
    }

    for(int i = 0; i<m;i++){
        for(int j =0; j<n; j++){
            cout<<arr[i][j];
        }
    }

    return 0;

    
}