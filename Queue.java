class Node{
    int data;
    Node next;
    
    Node(int value){
        this.data=value;
        this.next=null;
    }
}

class queue{
    Node front;
    Node rear;
    queue(){
        front=null;
        rear=null;
    }
    
    void enqueue(int data){
        Node NewNode = new Node(data);
        
        if(front==rear==null){
        NewNode.next=front=rear;
        }
        
        else{
            NewNode.next=front;
            front=NewNode;
        }
    }
    
    public int dequeue() {
       
        int data = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return data;
    }
}

class Main{
    public static void main(String args[]){
        
    }
}


