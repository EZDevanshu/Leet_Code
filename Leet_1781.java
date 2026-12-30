class Solution {
    public int beautySum(String s) {
        int sum = 0;

        for (int i = 0 ; i < s.length() ; i++) {

            int[] arr = new int[128];

            for(int j = i ; j < s.length() ; j++) {
                arr[s.charAt(j) - 'a']++;

                int max = 0;
                int min = Integer.MAX_VALUE;

                for(int k = 0 ; k < 128 ; k++) {
                    max = Math.max(max , arr[k]);
                    if(arr[k] != 0) {
                        min = Math.min(min , arr[k]);
                    }
                }
                sum += max - min;
            }
        }
        return sum;
    }
}