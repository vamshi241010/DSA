public class ImplementationOfLL {
    public static class Node {
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    public static class linkedList{
        int count =0;
        Node head = null;
        Node tail = null;
        void insertAtEnd(int val){
            Node temp = new Node(val);
            if(head == null){
                head = temp;
            }
            else{
                tail.next = temp;
            }
             tail = temp;
             count++;
        }
        void insertAtBeginning(int val){
            Node temp = new Node(val);
            if(head == null ){
                tail = temp;
            }
            else{
                temp.next = head;
            }
                head = temp;
                count++;
        }
        void insertAt(int idx,int val){
            Node temp = new Node(val);
            Node temp2 = head;
            if(idx == size()){
                insertAtEnd(val);
                return;
            }
            if(idx == 0){
                insertAtBeginning(val);
                return;
            }
            else if(idx <0|| idx>size()){
                System.out.println("wrong input check properly");
                return;
            }
            for(int i=1;i<=idx-1;i++){
                temp2 = temp2.next;
            }
            temp.next = temp2.next;
            temp2.next = temp;
            count++;

        }
        void display(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
        int size(){
            int count = 0;
            Node temp = head;
            while(temp!=null){
                count++;
                temp = temp.next;
            }
            return count;
        }
        void getElement(int idx){
            Node temp = head;
              if(idx <0|| idx>size()){
                System.out.println("wrong input check properly");
                return;
            }
            for(int i = 1;i<idx;i++){
                temp = temp.next;
            }
            System.out.println(temp.data);
        }
        void deleteElement(int idx){
            if(idx == 0){
                head = head.next;
                count--;
                return;
            }
            
            Node temp = head;
            for(int i=1;i<idx;i++){
                temp = temp.next;
            }
             if(temp.next.next==null){
            tail = temp;
            count--;
            return;
            }
            temp.next = temp.next.next;
            count--;
        }
    }
    public static void main(String[] args) {
        linkedList ll = new linkedList();
        ll.insertAtBeginning(1);
        ll.insertAtEnd(3);
        ll.insertAtEnd(4);
        //ll.display();
    //    System.out.println(ll.size());
    ll.insertAtBeginning(2);
    //ll.display();
    ll.insertAt(2, 7);
    ll.display();
    ll.getElement(0);
   System.out.println(ll.count);
   ll.deleteElement(2);
   ll.display();
    }
}
