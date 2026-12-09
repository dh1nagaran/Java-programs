class MyLinkedList {
    Node head=null;
    class Node{
        Node next;
        int val;
        Node(int val){
            this.val=val;
            this.next=null;
        }
    }

    public MyLinkedList() {
        
    }
    
    public int get(int index) {
        if(head==null){
            return -1;
        }
        Node head1=head;
        for(int i=0;i<index;i++){
            head1=head1.next;
            if(head1==null)return -1;
        }
        return head1.val;
    }
    
    public void addAtHead(int val) {
        Node newNode=new Node(val);
        newNode.next=head;  
        head=newNode;
    }
    
    public void addAtTail(int val) {
        if(head==null){
            head=new Node(val);
            return;
        }
        if(head.next==null){
            head.next=new Node(val);
             return;
        }
        Node newNode=new Node(val);
        Node head1=head;
        while(head1.next!=null){
            head1=head1.next;
        }
        newNode.next=null;
        head1.next=newNode;
    }
    
    public void addAtIndex(int index, int val) {
        if(index < 0) return;
        Node newNode = new Node(val);
        if(index == 0){
                newNode.next = head;
                head = newNode;
                return;
        }
        Node head1 = head;
        for(int i = 0; i < index-1; i++){
            if(head1 == null) return;
            head1 = head1.next;
        }
        if(head1 == null) return;
        newNode.next = head1.next;
        head1.next = newNode;
}
    
  public void deleteAtIndex(int index) {
    if(head == null) return;
    if(index == 0) {
        head = head.next;
        return;
    }

    Node head1 = head;
    for(int i = 0; i < index - 1; i++) {
        if(head1.next == null) return;
        head1 = head1.next;
    }

    if(head1.next == null) return;
    head1.next = head1.next.next;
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
