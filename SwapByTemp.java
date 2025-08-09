public class SwapByTemp {
    static void swap(int a,int b){
        System.out.println("before swapping " + " "+ a + " " + b);
        int temp=0;
        temp=a;
        a=b;
        b=temp;
 System.out.println("after swapping " + " " + a + " " + b);
    }
    public static void main(String[] args) {
        int a= 5;
        int b=3;
        swap(a,b);
       
    }
}
