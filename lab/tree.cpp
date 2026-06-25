#include<bits/stdc++.h>
using namespace std;

struct TreeNode {
    int val;
    TreeNode* left;
    TreeNode* right;

    TreeNode(int x) {
        val = x;
        left = right = NULL;
    }
};

// Function to build tree
TreeNode* buildTree(string str) {
    if(str.size() == 0) return NULL;

    vector<string> nodes;
    string temp;

    // Split by comma
    for(char c : str){
        if(c == ','){
            nodes.push_back(temp);
            temp = "";
        } else {
            temp += c;
        }
    }
    nodes.push_back(temp);

    // Root
    if(nodes[0] == "null") return NULL;
    TreeNode* root = new TreeNode(stoi(nodes[0]));

    queue<TreeNode*> q;
    q.push(root);

    int i = 1;

    while(!q.empty() && i < nodes.size()){
        TreeNode* curr = q.front();
        q.pop();

        // Left child
        if(nodes[i] != "null"){
            curr->left = new TreeNode(stoi(nodes[i]));
            q.push(curr->left);
        }
        i++;

        if(i >= nodes.size()) break;

        // Right child
        if(nodes[i] != "null"){
            curr->right = new TreeNode(stoi(nodes[i]));
            q.push(curr->right);
        }
        i++;
    }

    return root;
}

int main(){
    string input;
    cin >> input;

    TreeNode* root = buildTree(input);

    // Example: print root value
    if(root) cout << root->val << endl;
    cout << root->left->val << endl;
    cout << root->right->val << endl;

    return 0;
}