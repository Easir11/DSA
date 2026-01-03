import java.util.*;

class Node{
    int data;
    Node next;
    
    Node(int value){
        this.data=value;
        this.next=null;
    }
}

class LinkList{
    Node head;
    
    LinkList(){
        this.head=null;
    }
    
    void push(int value){
        Node NewNode = new Node(value);
        
        NewNode.next=head;
        head=NewNode;
    }
    
    void inserAfter(int target,int value){
        Node temp=head;
        
        Node NewNode = new Node(value);
        
        while(temp!=null){
            if(temp.data==value){
                NewNode.next=temp.next;
                temp.next=NewNode;
                return;
            }
            
            temp=temp.next;
        }
    }
    
    
    void deletNode(int data) {
    if (head == null) {
        System.out.println("Empty");
        return;
    }

    // Handle deletion of head node
    if (head.data == data) {
        head = head.next; // Update head pointer
        return;
    }

    Node temp = head;
    Node prev = null; // Initialize prev as null

    while (temp != null) {
        if (temp.data == data) {
            prev.next = temp.next; // Bypass the node to be deleted
            return;
        }
        prev = temp; // Update prev before moving temp
        temp = temp.next;
    }
}
    
    void DisplayNodes(){
        Node temp=head;
        
        while(temp!=null){
            
            System.out.println(temp.data);
            
            temp=temp.next;
        }
    }
}

class Main{
    public static void main(String args[]){
        
        
    }
}


