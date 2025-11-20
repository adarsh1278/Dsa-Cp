
import java.util.Scanner;



public class countDistict {
    




    public static long solve(String s, boolean tie , int ind, boolean lz) {
        if (ind == s.length()) return 1;

        int ub = (tie ? s.charAt(ind) - '0' : 9);
        long ans = 0;

        for (int i = 0; i <= ub; i++) {
            if (!lz && i == 0) continue;

            ans += solve(
                    s,
                    tie && (s.charAt(ind) - '0' == i),
                    
                    ind + 1,
                    lz && i == 0
            );
        }
        return ans;
    }

    public static long count(long x) {
        if (x < 0) return 0;
        return solve(Long.toString(x), true,  0, true);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        // long b = sc.nextLong();

        System.out.println(count(a)-1);
    }
}
