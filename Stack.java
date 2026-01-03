class Node{
    int data;
    Node next;
    
    Node(int value){
        this.data=value;
        this.next=null;
    }
}

class stack{
    Node top;
    stack(){
        top=null;
    }
    
    void push(int data){
        Node NewNode = new Node(data);
        NewNode.next=top;
        top=NewNode;
    }
    
    void pop(){
        int data=top.data;
        top=top.next;
        System.out.println("Top Value is: "+data);
    }
}

class Main{
    public static void main(String args[]){
        stack s1 = new stack();
        s1.push(10);
        s1.push(20);
        s1.pop();
        s1.pop();
    }
}


