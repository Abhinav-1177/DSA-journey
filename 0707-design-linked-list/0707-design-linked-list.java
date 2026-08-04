class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
class MyLinkedList {
    Node head;
    public MyLinkedList() {
        head=null;
    }
    
    public int get(int index) {
        Node temp=head;
        for(int i=0;i<index;i++){
            if(temp==null) return -1;
            temp=temp.next;
        }
        if(temp==null) return -1;
        return temp.data;
        
    }
    
    public void addAtHead(int val) {
        if(head==null){
            head=new Node(val);
        }
        else{
            Node newNode= new Node(val);
            newNode.next=head;
            head=newNode;
        }
        

    }
    
    public void addAtTail(int val) {
        if(head==null){
            head=new Node(val);
        }
        else{
            Node temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=new Node(val);
        }
        
    }

    
    public void addAtIndex(int index, int val) {
        if(index==0){
            addAtHead(val);
            return;
        }
        else{
            Node temp=head;
            for(int i=0;i<index-1;i++){
                if(temp==null) return;
                temp=temp.next;
            }
            if(temp==null) return;
            Node newNode=new Node(val);
            newNode.next=temp.next;
            temp.next=newNode;

        }

    }
    
    public void deleteAtIndex(int index) {
        if(head==null) return;
        if(index==0){
            head=head.next;
            return;
        }

        Node temp=head;
        for(int i=0;i<index-1;i++){
            temp=temp.next;
        }
        if(temp.next!=null) temp.next=temp.next.next;
        else if(temp==null || temp.next==null)  return;

    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */