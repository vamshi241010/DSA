
public class BubbleSort {
    
    public static void main(String[] args) {
            int n =5;
            int [] arr = {1,2,3,5,4};
            
            for(int i=0;i<n-1;i++){
                boolean flag = false;
                for(int j=0;j<n-i-1;j++){
                    if(arr[j]>arr[j+1]){
                        
                        int temp = arr[j];
                        arr[j] = arr[j+1];
                        arr[j+1] = temp;
                        flag = true;
                    }
                }
                if(!flag){
                    break;
                }
            }
            for(int i : arr){
                System.out.print(i + " ");
            }
        }
        }

