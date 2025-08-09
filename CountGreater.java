
import java.util.Scanner;

public class CountGreater {
    static int greater(int [] arr,int n){
        int count = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>n){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6};
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(greater(arr,n));;
    }
}
