public class Sample{
    public static void Buy(int n){
        if(n==0)return;
       Buy(n-1);
    System.out.print(n);
     
    }
    public static void main(String[] args) {
        int n = 5;
        Buy(n);
    }
}