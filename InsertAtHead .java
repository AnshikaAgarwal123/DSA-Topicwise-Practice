public class InsertAtHead {
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data= data;
            this.next= null;
        }
    }
    
        private Node head;
        private Node tail;
        private int size;

    public void InsertAtHead(int data){
        Node newnode= new Node(data);
        if(head==null && tail==null){
            head= newnode;
            tail= newnode;
        }
        else{
            newnode.next= head;
            head= newnode;
        }
        size++;
    }
    public void printlist(){
        Node curr= head;
        while(curr!=null){
            System.out.print(curr.data+"->");
            curr=curr.next;
        }
        System.out.println(size);
    }
    public static void main(String[] args) {
        InsertAtHead list= new InsertAtHead();
        list.InsertAtHead(10);
        list.InsertAtHead(20);
        list.InsertAtHead(30);
        list.InsertAtHead(40);
        list.printlist();
    }
}
