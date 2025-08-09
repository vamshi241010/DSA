import java.util.*;

public class HashMapBasics {
    public static void main(String[] args) {
        //syntax
        Map<String, Integer> mp = new HashMap<>();
        //adding elements
       mp.put("Akash", 21);
       mp.put("Yash", 16);
       mp.put("lav", 17);
       mp.put("Rishika", 19);
       mp.put("Harry", 18);
       //getting elements
       System.out.println(mp.get("Rishika"));
        System.out.println(mp.get("Rahul"));
        System.out.println(mp); // Output: {Alice=25, Bob=30}
        //changing or updating the values
        mp.put("Akash", 25);
        System.out.println(mp);
        //remove a haspmap
        //just pass the key to remove method
       System.out.println(mp.remove("Akash"));
        System.out.println(mp.get("Akash"));
        //checking key exists or not
        System.out.println(mp.containsKey("Akash"));
        System.out.println(mp.containsKey("lav"));
        //adding a new entry if key doesnt exist
        if(!mp.containsKey("Yash"))mp.put("Yash", 20);
        //or
        mp.putIfAbsent("Yash", 20);
        mp.putIfAbsent("Yashika", 21);
        //get all keys in hashmap
        System.out.println(mp.keySet());
        //get all values set
        System.out.println(mp.values());
        //get all entries
        System.out.println(mp.entrySet());
        //traversing all entries of hashmap
        for(String key : mp.keySet()){
            System.out.printf("age of %s is %d",key,mp.get(key));
            System.out.println();
        }
        System.out.println();
        for(Map.Entry<String,Integer> e : mp.entrySet()){
            System.out.printf("age of %s is %d\n",e.getKey(),e.getValue());
        }
        System.out.println();
        for(var e : mp.entrySet()){
            System.out.printf("age of %s is %d\n",e.getKey(),e.getValue());
        }
    }
}