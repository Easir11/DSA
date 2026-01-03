class Node{
    int data;
    Node next;
    Node prev;
    
    Node(int value){
        this.data=value;
        this.next=null;
        this.prev=null;
    }
}

class DoublyCircularLinkList{
    Node head;
    DoublyCircularLinkList(int value){
        this.head=null;
    }
    
    void push(int data){
        Node NewNode = new Node(data);
        if(head==null){
            NewNode.prev=head;
            NewNode.next=head;
            head=NewNode;
        }
        else{
            NewNode.next=head;
            NewNode.prev=head.prev;
            head.prev.next=NewNode;
            head.prev=NewNode;
            head=NewNode;
        }
    }
    
    
}