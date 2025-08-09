import java.util.Scanner;

public class MergeTwoSortedArrays {
    public static void merge(int [] arr,int l,int mid,int r){
        int n1 = mid-l+1;
        int n2 = r-mid;
        int [] left = new int[n1];
        int [] right = new int[n2];
        int i,j,k;
        for(i=0;i<n1;i++){
            left[i]=arr[l+i];
        }
        for(j=0;j<n2;j++){
           right[j] = arr[mid+1+j];
        }
        i=0;
        j=0;
        k=l;
        while(i<n1&&j<n2){
            if(left[i]<right[j]){
                arr[k++] = left[i++];
            }
            else{
                arr[k++] = right[j++];
            }
        }
        while(i<n1){
            arr[k++]=left[i++];
        }
        while(j<n2){
            arr[k++]=right[j++];
        }
    }
    public static void mergeSort(int [] arr,int l,int r){
        if(l>=r)return;
        int mid  = (l+r)/2;
        mergeSort(arr, l, mid);
        mergeSort(arr, mid+1, r);
        merge(arr,l,mid,r);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the first array size : ");
        int n = sc.nextInt();
        System.out.println("Enter the second array size : ");
        int m = sc.nextInt();
        int [] arr1 = new int[n];
        int [] arr2 = new int[m];
        System.out.println("enter the first array elements : ");
        for(int i=0;i<n;i++){
            arr1[i] = sc.nextInt();
        }
         System.out.println("enter the second array elements : ");
        for(int i=0;i<m;i++){
            arr2[i] = sc.nextInt();
        }
        int [] ans = new int[n+m];
        int i;
         for(i=0;i<n;i++){
            ans[i] = arr1[i];
         }
         for(int j=0;j<m;j++){
            ans[i++] = arr2[j];
         }
         mergeSort(ans, 0,n+m-1);
         for(int k=0;k<ans.length;k++){
            System.out.print(ans[k]);
         }
    }
}
