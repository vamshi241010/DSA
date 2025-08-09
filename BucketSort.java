import java.util.ArrayList;
import java.util.Collections;

public class BucketSort {
    static void bucketSort(float [] arr){
        int n = arr.length;
        ArrayList<Float>[] bucket = new ArrayList[n];

        for(int i=0; i<n; i++){
            bucket[i] = new ArrayList<>();
        }

        for(int i=0; i<n; i++){
            int bucketIndex = (int)(arr[i] * n);
            if (bucketIndex >= n) bucketIndex = n - 1; // Prevent index out of bounds
            bucket[bucketIndex].add(arr[i]);
        }

        for(ArrayList<Float> currBuck : bucket){
            Collections.sort(currBuck);
        }

        int index = 0;
        for(ArrayList<Float> currBuck : bucket){
            for(float num : currBuck){
                arr[index++] = num;
            }
        }
    }

    public static void main(String[] args) {
        float [] arr = {0.5f, 0.4f, 0.3f, 0.2f, 0.1f};
        bucketSort(arr);
        for(float i : arr){
            System.out.println(i);
        }
    }
}