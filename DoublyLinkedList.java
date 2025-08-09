public class DoublyLinkedList {
    public static boolean ispalidrone(Node head){
        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        Node tail = temp;
        while(head!=tail){
            if(head.data!=tail.data){
                return false;
            }
            head = head.next;
            tail = tail.prev;
        }
        return true;
    }
    
     public static Node insertAtBeginning(Node head,int val){
            Node temp = new Node(val);
           temp.next = head;
           head.prev = temp;
           head = temp;
           return head;
        }
        public static void insertAtEndByHead(Node head,int val){
            Node f = new Node(val);
            Node temp = head;
            while(temp.next!=null){
                temp = temp.next;
            }
            temp.next = f;
            f.prev = temp;
        }
        public static Node insertAtEndByTail(Node tail,int val){
            Node f = new Node(val);
            tail.next = f;
            f.prev = tail;
            tail = f;
            return tail;
        }
    public static class Node{
        int data;
        Node next;
        Node prev;
        Node(int data){
            this.data = data;
        }
    }
    public static void display(Node head){
    Node temp = head;
    while(temp!=null){
        System.out.print(temp.data + " ");
        temp = temp.next;
    }
    System.out.println();
    }
    public static void display2(Node tail){
    Node temp = tail;
    while(temp!=null){
        System.out.print(temp.data + " ");
        temp = temp.prev;
    }
    System.out.println();
    }
    public static void displayRandom(Node node){
        Node temp = node;
        while(temp.prev!=null){
            temp=temp.prev;
        }
        while(temp!=null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(3);
        Node e = new Node(1);
        Node f = new Node(1);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        f.next = null;
        a.prev = null;
        b.prev = a;
        c.prev = b;
        d.prev = c;
        e.prev = d;
        f.prev = e;
        // display2(e);
        // displayRandom(e);
        // System.out.println(d.prev.data);
    //  insertAtEndByHead(a, 6);
    //     display(a);
    if(ispalidrone(a)){
        System.out.println("yes");
    }
    else{System.out.println("no");}
    }
}
