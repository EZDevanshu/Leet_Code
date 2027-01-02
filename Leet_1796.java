
class Solution {
    public int secondHighest(String s) {
        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        String num = "0123456789";

        for (int i = 0; i < s.length(); i++) {
            if (num.indexOf(s.charAt(i)) != -1) {
                pq.add(s.charAt(i) - '0');
            }
        }

        if (pq.isEmpty()) {
            return -1;
        } else {
            int x = pq.peek();

            while (!pq.isEmpty() && pq.peek() == x) {
                pq.poll();
            }

            if (!pq.isEmpty()) {
                return pq.peek();
            }
        }

        return -1;
    }
}