public class SwapWithoutTemp {
    static void swap(int a,int b){
        System.out.println("before swapping " + " "+ a + " " + b);
       a = a+b;
       b=a-b;
       a=a-b;
 System.out.println("after swapping " + " " + a + " " + b);
    }
    public static void main(String[] args) {
        int a= 5;
        int b=3;
        swap(a,b);
       
    }
}
