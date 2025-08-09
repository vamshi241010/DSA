public class LinkedListImplementationOfStacks {
    public static class ListNode{
        int val;
        ListNode next;
         ListNode(int val){
            this.val = val;
        }
    }
    public static class LLStack{
       private ListNode head = null;
        private int size = 0;
        void push(int x){
            ListNode temp = new ListNode(x);
            temp.next = head;
            head = temp;
            size++;
        }
        int pop(){
            if(head==null){
                System.out.println("ur stack is empty : ERROR 404");
                return -1;
            }
            int top = head.val;
            head = head.next;
            size--;
            return top;
        }
        int peek(){
             if(head==null){
                System.out.println("ur stack is empty : ERROR 404");
                return -1;
            }
            return head.val;
        }
        void displayRev(){
            ListNode dummy = head;
            while(dummy!=null){
                System.out.print(dummy.val + " ");
                dummy = dummy.next;
            }
            System.out.println();
        }
        void displayRec(ListNode h){
            if(h == null)return;
            displayRec(h.next);
            System.out.print(h.val  + " ");
        }
        void display(){
            displayRec(head);
            System.out.println();
        }
        int size(){
            return size;
        }
        boolean isEmpty(){
            return size==0;
        }

    }
    public static void main(String[] args) {
        LLStack st = new LLStack();
       st.push(4);
       st.display();
       st.push(5);
       st.display();
       st.push(1);
       st.display();
       System.out.println(st.size());
       st.pop();
       st.display();
       System.out.println(st.size());
       st.push(7);
       st.display();
       st.push(0);
       st.display();
    }
}
