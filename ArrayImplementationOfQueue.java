public class ArrayImplementationOfQueue {
    public static class queueArray{
        int f = -1;
        int r = -1;
        int size = 0;
        int [] arr = new int[100];
        public void add(int val){
            if(r==arr.length-1){
                System.out.println("queue is full");
                return;
            }
            if(f==-1){
                 f = r = 0;
                 arr[r]=val;
            }
            else{
            arr[++r] = val;
            }
            size++;
        }
        public int remove(){
            if(size==0){
                System.out.println("queue is empty ");
                return -1;
            }
            int top = arr[f];
            arr[f] = 0;
            f++;
            size--;
            return top;
        }
        public int peek(){
            return arr[f];
        }
        public boolean isEmpty(){
            return size==0;
        }
        void display(){
            if(size==0){
                System.out.println("queue is empty ");
                return;
            }
            for(int i=f;i<=r;i++){
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        queueArray q = new queueArray();
        q.display();
        q.add(1);
        q.add(2);
        q.add(3);
        q.display();
        q.remove();
        q.display();
        
    }
}
