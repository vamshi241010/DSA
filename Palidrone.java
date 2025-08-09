import java.util.Scanner;

public class Palidrone {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
    int [] arr= new int[n];
    for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
    }
    for(int i=0;i<(n/2)+1;i++){
        if(arr[i]!=arr[n-i-1]){
            System.out.println("not a palidrone");
            return;
        }
        
    }
    System.out.println("palidrone");
    }
}
