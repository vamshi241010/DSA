import java.util.Scanner;

public class QuickSortPractice {
  public static int pivotIndex(int []arr,int st,int end){
    int pivot = arr[st];
    int count = 0;
    for(int i=st+1;i<=end;i++){
      if(arr[i]<=pivot){
        count++;
      }
    }
     int pivot_index = st+count;
      int temp = arr[pivot_index];
      arr[pivot_index] = arr[st];
      arr[st] = temp;
      int i=st;
      int j=end;
      while(i<pivot_index&&j>pivot_index){
        while(arr[i]<pivot){
          i++;
        }
        while(arr[j]>pivot){
          j--;
        }
         if(i<pivot_index&&j>pivot_index){
            int x = arr[i];
            arr[i]=arr[j];
            arr[j] = x;
            i++;
            j--;
        }
      }
    return pivot_index;
  }
  public static void sort(int []arr,int st,int end){
    if(st>=end)return;
    int pi = pivotIndex(arr,st,end);
    sort(arr,0,pi-1);
    sort(arr,pi+1,end);
  }
  @SuppressWarnings("resource")
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n =sc.nextInt();
    int [] arr = new int[n];
    for(int i=0;i<n;i++){
      arr[i] = sc.nextInt();
    }
    sort(arr,0,n-1);
    for(int num : arr){
      System.out.print(num + " ");
    }
  }  
}
