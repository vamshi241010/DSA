import java.util.*; 
public class DisJointSet {
    List<Integer> rank = new ArrayList<>();
   List<Integer> parent = new ArrayList<>();
    public DisJointSet(int n){
   for(int i=0;i<=n;i++){
    rank.add(0);
    parent.add(i);
   }
    }
    public int findUParent(int node){
        if(node == parent.get(node)){
            return node;
        }
        int ulp = findUParent(parent.get(node));
        parent.set(node, ulp);
        return parent.get(node);
    }
    public void UnionByRank(int u,int v){
        int ulp_u = findUParent(u);
        int ulp_v = findUParent(v);
        if(ulp_u == ulp_v)return;
        if(rank.get(ulp_u) < rank.get(ulp_v)){
            parent.set(ulp_u, ulp_v);
        }
        else if(rank.get(ulp_v) < rank.get(ulp_u)){
            parent.set(ulp_v, ulp_u);
        }
        else{
            parent.set(ulp_v, ulp_u);
            int rankU = rank.get(ulp_u);
            rank.set(ulp_u,rankU + 1);
        }
    }
    public static void main(String[] args) {
        DisJointSet ds = new DisJointSet(7);
        ds.UnionByRank(1,2);
        ds.UnionByRank(2, 3);
        ds.UnionByRank(4, 5);
        ds.UnionByRank(6, 7);
        ds.UnionByRank(5, 6);
        if(ds.findUParent(3) == ds.findUParent(7)){
            System.out.println("same");
        }
        else{
            System.out.println("not same");
        }
        if(ds.findUParent(4)==ds.findUParent(7)){
            System.out.println("same");
        }
        ds.UnionByRank(3, 7);
        if(ds.findUParent(3)== ds.findUParent(7)){
            System.out.println("same");
        }
        else{
            System.out.println("not same");
        }
        for(int i=0;i<=7;i++){
        int x = ds.rank.get(i);
        System.out.print(x + " ");
        }
    }
}
