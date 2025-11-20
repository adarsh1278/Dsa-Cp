
import java.util.*;

public class ValidParenthisis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        Stack<Integer> st = new Stack<>();
        int ans = 0;
        int count = 0;  

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i); 
            if (ch == '(') {
                st.push(i);
            } else {
                if (!st.isEmpty() && s.charAt(st.peek()) == '(') {
                    st.pop();
                } else {
                    st.push(i);
                }
            }
        }

        if (st.isEmpty()){
            System.out.println(s.length() +" " + 1);
            return;
        };

        int[] a = new int[st.size() + 2];
        a[0] = -1;
        a[a.length - 1] = s.length();

        for (int i = st.size(); i > 0; i--) {
            a[i] = st.pop();
        }

        for (int i = 1; i < a.length; i++) {
            int curr = a[i] - a[i - 1] - 1;
            if (curr == ans) {
                count++;
            } else if (curr > ans) {
                count = 1;
                ans = curr;
            }
        }
if(ans==0){
    count=1;
}
        System.out.println(ans + " " + count);
    }
}
