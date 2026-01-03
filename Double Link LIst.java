class Node{
    int data;
    Node pre;
    Node next;
    
    Node(int v){
        this.data=v;
        this.pre=null;
        this.next=null;
    }
}

class LinkList{
    Node head;
    
    LinkList(){
        this.head=null;
    }
    
    void insert_node(int data){
        Node newnode = new Node(data);
        
        newnode.next=head;
        newnode.pre=null;
        
        if(head!=null){
            head.pre = newnode;
        }
        
        head=newnode;
    }
    
    void insertafter(int target,int value){
        Node current = head;
        
        while(current!=null){
            
            if(current.data=value){
                Node newnode = new Node(value);
                
                newnode.next=current.next;
                newnode.pre=newnode;
                
                if(current.next!=null){
                    current.next.pre=newnode;//problem
                }
            }
            current=current.next;
            
            break;
        }
    }
}