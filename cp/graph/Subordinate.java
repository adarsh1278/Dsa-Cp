import java.util.*;

 class Subordianate {

   
    public static int height(int node, int[] v, ArrayList<ArrayList<Integer>> adj) {
        v[node] = 1;
        int h = 1;
        for (int child : adj.get(node)) {
            if (v[child] == 0) {
                h = Math.max(h, 1 + height(child, v, adj));
            }
        }
        return h;
    }
  

    public  static  int dfs(int node  , ArrayList<ArrayList<Integer>> adj , int ans[]){
        if(adj.get)
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] a = new int[n];
        for (int i = 1; i < n; i++) {
            a[i] = sc.nextInt()-1;
        }

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 1; i < n; i++) {
            if (a[i] != -2 && a[i] != i) {  
                adj.get(a[i]).add(i);
            }
        }

        int ans = 1;

        for (int i = 0; i < n; i++) {
            if (a[i] == -2) { 
                int[] v = new int[n];  
                ans = Math.max(ans, height(i, v, adj));
            }
        }

        System.out.println( ans);
    }
}
