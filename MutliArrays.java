
import java.util.Arrays;

class MultiExample{
    void demoArrays(){
        int [][] ages = new int[2][3];
        ages[0][0]=1;
         ages[0][1]=2;
          ages[0][2]=3;
           ages[1][0]=4;
            ages[1][1]=5;
             ages[1][2]=6;
               for(int[] age : ages){
                System.out.println(Arrays.toString(age));
             }
             System.out.println(ages[0][1]);
             String [][] names = {{"hello","hi"},{"hi","hello"}};
             System.out.println(names.length);
             for(int i=0;i<ages.length;i++){
                for(int j=0;j<ages[i].length;j++){
                    System.out.println(ages[i][j]);
                }
             }

    }
}
public class MutliArrays {
    public static void main(String[] args) {
        MultiExample obj = new MultiExample();
        obj.demoArrays();
    }
}
