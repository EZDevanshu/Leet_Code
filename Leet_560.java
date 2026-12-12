class Solution {
    public int subarraySum(int[] arr, int k) {
        HashMap<Integer , Integer> mp = new HashMap<>();
        mp.put(0, 1);

        int totalCount = 0;
        int prefix = 0;
        for (int x : arr) {
            prefix += x;

            if (mp.containsKey(prefix - k)) {
                totalCount += mp.get(prefix - k);
            }

            mp.put(prefix , mp.getOrDefault(prefix , 0) + 1);
        }
        return totalCount;
    }
}