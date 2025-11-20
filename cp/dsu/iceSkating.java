import java.util.*;

class Dsu{
    int p[];
    int s[];
    public Dsu(int n){
        p = new int[n];
        s = new int[n];
        for(int i=0;i<n;i++){
            p[i]=i;
            s[i]=1;
        }
    }

    public int get(int u){
        if(p[u]==u) return u;
        return p[u]=get(p[u]);
    }

    public void union(int u, int v){
        int pu = get(u);
        int pv = get(v);
        if(pu != pv){
            if(s[pu] > s[pv]){
                p[pv] = pu;
                s[pu] += s[pv];
            } else {
                p[pu] = pv;
                s[pv] += s[pu];
            }
        }
    }
}

public class iceSkating {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] a = new int[n][2];

        Dsu dsu = new Dsu(2005);

        for(int i=0;i<n;i++){
            a[i][0] = sc.nextInt();
            a[i][1] = sc.nextInt();
            dsu.union(a[i][0], 1001 + a[i][1]);
        }

        HashSet<Integer> roots = new HashSet<>();

        for(int i=0;i<n;i++){
            int x = a[i][0];
            int y = 1001 + a[i][1];

            roots.add(dsu.get(x));
            roots.add(dsu.get(y));
        }

        System.out.println(roots.size() - 1);
    }
}
