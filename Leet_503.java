import java.util.*;

public class Leet_503{
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();

        for (int i = arr.length - 1; i >= 0 ; i--) {
            if (st.empty() || arr[st.peek()] > arr[i]) {
                st.push(i);
            }
            else {
                while (arr[st.peek()] <  arr[i] && st.empty()) {
                    int ind = st.peek();
                    f[idx] = arr[i];
                }
                st.pop();
                st.push(i);
             }
        }
    }
}