import java.util.*;

public class BasicofQueues{
    public static void main(String[] args) {
        Queue<Integer> q = new ArrayDeque<>();
         Queue<Integer> h = new ArrayDeque<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        while(!q.isEmpty()){
            int top = q.remove();
            System.out.print(top + " ");
            h.add(top);
        }
        System.out.println();
        while(!h.isEmpty()){
            q.add(h.poll());
        }
        System.out.println(q);
    }
}