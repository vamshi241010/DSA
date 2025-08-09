

class ArraysExample{
    void demoArrays(){
    int [] arr = new int[3];
   arr[0]=1;
   arr[1]=2;
   arr[2]=3;
   System.out.println(arr[0]);
   System.out.println(arr[1]);
   System.out.println(arr[2]);
   for(int ar : arr){
    System.out.println(ar);
   }
   int j=0;
   while(j<3){
    System.out.println(arr[j]);
    j++;
   }

   String names [] = {"hello","hi","whatsup"};
   System.out.println(names[0]);
   System.out.println(names[1]);
   System.out.println(names[2]);
    }
}
public class Array {
    public static void main(String[] args) {
      ArraysExample obj = new ArraysExample();
      obj.demoArrays();

    }
}
