
import java.util.ArrayList;

public class WrapperClasses {
    public static void main(String[] args) {
        ArrayList<Integer> list = new  ArrayList<Integer>();
        //add element
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        //get an element
        System.out.println(list.get(2));
        //for loop
        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i));
        }
        //print the array list
        System.out.println(list);
        // add at some index i 
        list.add(1, 2);
        System.out.println(list);
        //modify
        list.set(1, 100);
        System.out.println(list);
        //remove
        list.remove(1);
        System.out.println(list);
        System.out.println(list.contains(100));
    }
}
