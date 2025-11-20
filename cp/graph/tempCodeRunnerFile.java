import java.util.*;

public class Circumeference {
  static int d = 0;

public static int dfs(ArrayList<ArrayList<Integer>> adj, int node, int[] v) {
    v[node] = 1;

    int max1 = 0; 
    int max2 = 0; 

    for (int it : adj.get(node)) {
        if (v[it] == 0) {
            int h = 1 + dfs(adj, it, v);

        
            if (h > max1) {
                max2 = max1;
                max1 = h;
            } else if (h > max2) {
                max2 = h;
            }
        }
    }

  
    d = Math.max(d, max1 + max2);

    return max1;
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); 
        int m = n - 1;        

       
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            adj.get(u).add(v);
            adj.get(v).add(u);
           
        }

       
       
        int v[] = new int[n+1];
        dfs(adj , 1 ,v);
        System.out.println(3*d);
    }
}
