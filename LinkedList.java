public class LinkedList {
    public static void display(Node head){
        while(head!=null){
            System.out.println(head.data);
            head = head.next;
        }
    }
     public static void length(Node head){
        int count = 0;
        while(head!=null){
            count++;
            head = head.next;
        }
        System.out.println(count);
    }
    public static void display1(Node head){
        if(head == null) return ;
        System.out.println(head.data);
        display1(head.next);
    }
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(10);
        Node c = new Node(15);
        Node d = new Node(20);
        Node e = new Node(25);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
//   //displaying in worst way linear display
//   System.out.println(a.data);
//    System.out.println(b.data);
//     System.out.println(c.data);
//      System.out.println(d.data);
//       System.out.println(e.data);
//       //better way
//       System.out.println(a.data);
//       System.out.println(a.next.data);
//       System.out.println(a.next.next.data);
//       System.out.println(a.next.next.next.data);
//       System.out.println(a.next.next.next.next.data);
//      //good approach
//     Node temp = a;
//     for(int i=1;i<=5;i++){
//         System.out.println(temp.data);
//         temp = temp.next;
//     }
//     //best appraoch
//     Node x = a;
//     while(x.next!=null){
//         System.out.println(x.data);
//         x=x.next;
//     }
// display1(a);
// System.out.println(a.data);
// display(a);
length(a);
    }
}
