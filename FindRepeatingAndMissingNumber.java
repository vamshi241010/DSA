import java.util.Scanner;

public class FindRepeatingAndMissingNumber {
    public static void sort(int [] arr){
        int n = arr.length;
    int [] count = new int[n+1];
    for(int i=0;i<n;i++){
        count[arr[i]]++;
    }
    int A = -1;
    int B = -1;
    for(int i=1;i<count.length;i++){
        if(count[i]==0){
            A = i;
        }
        if(count[i]>1){
            B=i;
        }
        if(A!=-1 && B!=-1){
            System.out.println("The Repeating Number is : "+B);
            System.out.println("The Missing Number is :"+A);
            return;
        }
    }
    }
    public static void main(String[] args){
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("enter the first array size : ");
            int n = sc.nextInt();
            int [] arr = new int[n];
            System.out.println("enter the first array elements : ");
            for(int i=0;i<n;i++){
                arr[i] = sc.nextInt();
            }
            sort(arr);
        }
    }
}
