#include<bits/stdc++.h>
using namespace std;

int main(){
    int n, m;
    cout << "Enter number of nodes and edges: ";
    cin >> n >> m;

    vector<vector<int>> adj(n + 1);

    cout << "Enter edges (u v): ";
    for(int i = 0; i < m; i++){
        int u, v;
        cin >> u >> v;
        adj[u].push_back(v);
        adj[v].push_back(u);
    }

    int node;
    cout << "Enter node: ";
    cin >> node;

    if(node < 1 || node > n){
        cout << "Invalid node\n";
        return 0;
    }

    cout << "Neighbors of node " << node << ": ";
    for(auto it : adj[node]){
        cout << it << " ";
    }
    cout << endl;

    return 0;
}