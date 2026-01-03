static class Node {
    int data;
    Node left;
    Node right;

    Node(int value) {
        this.data = value;
        this.left = null;
        this.right = null;
    }
}

static class BinaryTree {
    int idx = -1;

    public static Node buildtree(int nodes[]) {
        idx++;
        if (nodes[idx] == -1) {
            return null;
        }
        Node NewNode = new Node(nodes[idx]);
        NewNode.left = buildtree(nodes);
        NewNode.right = buildtree(nodes);

        return NewNode;
    }
}

public static void Preorder(Node root) {
    if (root == null) {
        return;
    }
    System.out.println(root.data);
    Preorder(root.left);
    Preorder(root.right);
}

public static void Inorder(Node root) {
    if (root == null) {
        return;
    }
    Preorder(root.left);
    System.out.println(root.data);
    Preorder(root.right);
}

public static void Inorder(Node root) {
    if (root == null) {
        return;
    }
    Preorder(root.left);
    Preorder(root.right);
    System.out.println(root.data);
}



public static void levelorder(Node root){
    Queue<Node>q = new LinkedList<>();
    q.add(root);
    q.add(null);
    
    while(!q.isEmpty()){
        Node currNode=q.remove();
        if(currNode==null){
         System.out.println();
          if(q.isEmpty()){
              break;
          }
          else{
              q.add(null);
          }
        }
        
        else{
            System.out.println(currNode.data+" ");
            if(currNode.left!=null){
                q.add(currNode.left);
            }
            if(currNode.right!=null){
                q.add(currNode.left);
            }
        }
    }
}

public int CountNodes(Node root){
    if(root==null){
        return;
    }
    int leftnodes=CountNodes(root.left);
    int righttnodes=CountNodes(root.right);
    
    return leftnodes+righttnodes+1;
}

public static void main(String args[]) {
    int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};

    BinaryTree tree = new BinaryTree();
    Node root = tree.buildtree(nodes);
    Preorder(root);
}
