import java.util.LinkedList;

public class ImplementingHashmap {
    static class MyHashMap<K ,V>{
        public static final int DEFAULT_CAPACITY = 4;
        public static final float DEFAULT_LOAD_FACTOR = 0.75f;
        
        private class Node{
            K key;
            V value;
            Node(K key,V value){
                this.key = key;
                this.value = value;
            }
        }
        int n;
        private LinkedList<Node>[] buckets;
        private void initBuckets(int N){
            buckets = new LinkedList[N];
            for(int i=0;i<buckets.length;i++){
                buckets[i] = new LinkedList<>();
            }
        }
        public MyHashMap(){
            initBuckets(DEFAULT_CAPACITY);
        }
        private int HashFunc(K key){
            int hc = key.hashCode();
            return (Math.abs(hc))%buckets.length;
        }
     public int size(){//return the number of entries in map
        return n;
     }
     //traverses the ll and looks for a node with key if found returns its index else return -1;
     private int searchInBucket(LinkedList<Node> ll,K key){
        for(int i=0;i<ll.size();i++){
            if(ll.get(i).key==key){
                return i;
            }
        }
        return -1;
     }
     private void rehash(){
        LinkedList<Node>[] oldBuckets = buckets;
        initBuckets(oldBuckets.length*2);
        n=0;
        for(var bucket : oldBuckets){
            for(var node : bucket){
                put(node.key, node.value);
            }
        }
     }
     public void put(K key,V value){//insert or update
        int bi = HashFunc(key);
        LinkedList<Node> currBucket = buckets[bi];
         int ei = searchInBucket(currBucket,key);
         if(ei == -1){//key doesnt exist we have to enter a new Node
            Node node = new Node(key,value);
            currBucket.add(node);
            n++;
         }
         else{//update case
            Node currNode = currBucket.get(ei);
            currNode.value = value;
         }
         if(n>=buckets.length*DEFAULT_LOAD_FACTOR){
            rehash();
         }
     }
     public V get(K key){
        int bi = HashFunc(key);
        LinkedList<Node> currBucket = buckets[bi];
        int ei = searchInBucket(currBucket, key);
        if(ei == -1){
            return null ;
        }
        else{
            Node currNode = currBucket.get(ei);
            return currNode.value;
        }
     }
     public V remove(K key){
        int bi = HashFunc(key);
        LinkedList<Node> currBucket = buckets[bi];
        int ei = searchInBucket(currBucket, key);
        if(ei==-1){//key doesnt exist
            return null;
        }
        else{
            Node currNode = currBucket.get(ei);
            V val = currNode.value;
            currBucket.remove(ei);
            n--;
            return val;
        }
     }
    }
    public static void main(String[] args) {
       MyHashMap<String , Integer> mp = new MyHashMap<>(); 
       mp.put("Akshay", 2);
       mp.put("Roshan", 3);
       mp.put("Rahul", 4);
       mp.put("Venky", 5);
       //changing the value of akash
       mp.put("Akshay", 30);
       int x = mp.get("Akshay");
       System.out.println(x);
       int y = mp.remove("Roshan");
       System.out.println(y);
       System.out.println(mp.get("Rahul"));
    }
}