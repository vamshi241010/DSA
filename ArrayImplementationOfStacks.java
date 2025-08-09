public class ArrayImplementationOfStacks {
    public static class Stack{
        private final int [] arr = new int[100];
        private int idx = 0;
        void push(int x){
            if(isFull()){
                System.out.println("stack is full");
                return;
            }
            arr[idx] = x;
            idx++;
        }
        int peek(){
            if(idx==0){
                System.out.println("stack is empty ");
                return Integer.MIN_VALUE;
            }
           return arr[idx-1];
        }
        @SuppressWarnings("unused")
        int pop(){
         if(idx==0){
                System.out.println("stack is empty ");
                return Integer.MIN_VALUE;
            }
            int top = arr[idx-1];
            arr[idx-1] = 0;
            idx--;
            return top;
        }
        int size(){
            return idx;
        }
        @SuppressWarnings("unused")
       boolean isEmpty(){
        return size()==0;
       }
        boolean isFull(){
            return idx==arr.length;
        }
       void display(){
        for(int i=0;i<idx;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
       }
        @SuppressWarnings("unused")
       int capacity(){
        return arr.length;
       }
    }
    public static void main(String[] args) {
        Stack st = new Stack();
       System.out.println(st.peek());
        st.push(1);
        st.push(2);
      st.push(3);
      st.push(4);
      st.push(5);
      st.display();
      System.out.println(st.isFull());
      st.push(6);
    }
}
