// **VV important

import java.util.*;
public class ReorderQueueInterleave1sthalfWith2ndhalf {
    public static void main(String[] args) {
        Queue<Integer> q = new ArrayDeque<>(); 
        Stack<Integer> st = new Stack<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        int n = q.size()/2;
        System.out.println(n);
        //step 1 : remove half elements from queue and send to stack  1 2 3 4
        for(int i=1;i<=n;i++){
            st.push(q.remove());
        }
        System.out.println(q);
        //step 2 : move the all elements from stack to queue    5 6 7 8 4 3 2 1 
        while(!st.isEmpty()){
            q.add(st.pop());
        }
        System.out.println(q);
        //step 3 : then second half to stack  5 6 7 8
        for(int i=1;i<=n;i++){
            st.push(q.remove());
        }
        //step 4 : one element from stack one from queue   8 4 7 3 6 2 5 1
        while(!st.isEmpty()){
            q.add(st.pop());
            q.add(q.remove());
        }
       // step 5 : reverse 1 5 2 6 3 7 4 8
       while(!q.isEmpty()){
        st.push(q.remove());
       }
       while(!st.isEmpty()){
        q.add(st.pop());
       }
       System.out.println(q);
    }
}
