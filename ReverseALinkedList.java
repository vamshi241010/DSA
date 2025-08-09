public class ReverseALinkedList{
    public static Node reverse(Node head){
        if(head.next==null){
            return head;
        }
        Node newHead = reverse(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }
    public static void display(Node temp){
        if(temp==null)return;
        System.out.println(temp.val);
        display(temp.next);

    }
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(1);
         Node b = new Node(2);
          Node c = new Node(3);
           Node d = new Node(4);
            Node e = new Node(5);
            a.next = b;
            b.next = c;
            c.next = d;
            d.next = e;
            Node agla = null;
            Node prev = null;
            Node curr  = a;
        while(curr!=null){
            agla = curr.next;
            curr.next = prev;
            prev = curr;
            curr = agla;
        }
        
        display(prev);
    }
}