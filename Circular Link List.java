class Node{
    int data;
    Node next;
    
    Node(int value){
        this.data=value;
        this.next=null;
    }
}

class CircularLinkList{
    
    Node head;
    
    CircularLinkList(){
        this.head=null;
    }
    
    void push(int value){
        Node NewNode = new Node(value);
        if(head==null){
            head=NewNode;
            head.next=head;//problem
        }
        else{
            Node temp = head;
            while(temp.next!=head){ //problem
                temp=temp.next; //problem
            }
            temp.next=NewNode;
            NewNode.next=head;
            head=NewNode;
        }
    }
    
    void insertafter(int prev_data,int new_data){
        Node NewNode = new Node(new_data);
        
        if(head==null){
            System.out.println("Empty");
        }
        else{
            Node temp=head;
            while(temp.next!=head){
                if(temp.data==prev_data){
                    Node NewNode = new Node(new_data);
                    NewNode.next=temp.next;
                    temp.next=NewNode;
                    return;
                }
                temp=temp.next;
            }
        }
    }
    
    void display(){
    Node temp = head;
        while (temp.next != head) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
} 







