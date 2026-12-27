class Solution {
    public int[] asteroidCollision(int[] arr) {
        Stack<Integer> st = new Stack<>();

        for (int a : arr) {
            boolean exe = false;

            while (!st.isEmpty() && st.peek() > 0 && a < 0) {
                if(st.peek() < -a) {
                    st.pop();
                }
                else if(st.peek() == -a) {
                    st.pop();
                    exe = true;
                    break;
                }
                else {
                    exe = true;
                    break;
                }
            }

            if(!exe) {
                st.push(a);
            }
        }    

        int[] res = new int[st.size()];

        for(int i = res.length - 1 ; i >= 0 ; i--) {
            res[i] = st.pop();
        }

        return res;
   }
}