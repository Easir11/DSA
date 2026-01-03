import java.util.*;

class Node {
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
        Node newNode = new Node(value);
        newNode.next=head;
        head=newNode;
    }
    
    void PrintList(){
        Node temp=head;
        
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
    
}

class Main{
    public static void main(String args[]){
        LinkList list1= new LinkList();
        list1.push(10);
        list1.PrintList();
    }
}




