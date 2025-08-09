import java.util.Scanner;

public class Max {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
    int [] arr= new int[n];
    for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
    }
    int ans = -1;
    int max =arr[0];
    for(int i=1;i<arr.length;i++){
             if(max<arr[i]){
                max = arr[i];
                 ans = i;
             }
    }
    System.out.println(ans);
        }
    }
}
