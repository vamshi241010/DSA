import java.util.*;
public class ArrayOccurence {
    static int countOfOccurence(int [] arr,int x){
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int arr [] = {1,2,4,1,2,2,1};
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the finding element : ");
        int n = sc.nextInt();
       System.out.println( countOfOccurence(arr, n));

    }
}
