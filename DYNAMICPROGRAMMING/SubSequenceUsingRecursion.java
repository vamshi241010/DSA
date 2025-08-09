public class SubSequenceUsingRecursion {
    static int count=1;
    public static void print(String s,int index,String curr){
        if(index==s.length()){
            System.out.print(count++ + curr+ " ");
            return;
        }
        print(s,index+1,curr+s.charAt(index));
          print(s,index+1,curr);
    }
    public static void main(String[] args) {
        String s = "bbbab";
        print(s,0,"");
    }
}
