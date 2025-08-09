import java.util.Scanner;

public class SelectionSortPractice {
   public static void main(String[] args) {
     @SuppressWarnings("resource")
     Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int [] arr = new int[n];
    for(int i=0;i<n;i++){
        arr[i] = sc.nextInt();
    }
    for(int i=0;i<n-1;i++){
        int min_index = i;
        for(int j=i+1;j<n;j++){
            if(arr[j]<arr[min_index]){
                min_index = j;
            }
        }
        if(min_index!=i){
            int temp = arr[min_index];
            arr[min_index] = arr[i];
            arr[i] = temp;
        }
    }
     for(int i : arr){
                System.out.print(i + " ");
            }
   } 
}
