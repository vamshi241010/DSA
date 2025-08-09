class ArraysExample{
    static void printArrays(int [] a){
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+ " ");
        }
        System.out.println();
    }
    int [] arr = {1,2,5,4,3};
    int [] arr_2 = arr;
    public int searchingAnElement(int x){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                return i;
            }
        }
        return -1;
    }
    void maxElement(){
        int max = arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
          System.out.println("max " + max);
    }
    void sumOfElements(){
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        System.out.println(sum);
        System.out.println("original");
        arr[1]=0;
        printArrays(arr);
        System.out.println("copied");
        arr_2[0]=0;
        printArrays(arr_2);
    }
    
}
public class SumOfArrays {
    public static void main(String[] args) {
        ArraysExample obj = new ArraysExample();
        obj.sumOfElements();
        obj.maxElement();
       System.out.println("the index is " + obj.searchingAnElement(3));
      
    }
}
