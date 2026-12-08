import java.util.Arrays;
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];

        // multiplication for left side...
        result[0] = 1;
        for(int i = 1 ; i < nums.length ; i++){
            result[i] = result[i - 1] * nums[i - 1];
        }

        // right side multiplication......
        int rightSideMultiplication = 1;
        for(int i = nums.length - 1 ; i >= 0 ; i--){
            result[i] *= rightSideMultiplication;
            rightSideMultiplication *= nums[i];
        }
        return result;
    }
}

class Leet_238{
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};

        Solution obj = new Solution();
        int[] ans = obj.productExceptSelf(arr);

        for(int i = 0 ; i < arr.length ; i++){
            System.out.print(ans[i]+",");
        }
    }
}


// date : 8/12/2026

class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];

        for(int i = 0 ; i < nums.length ; i++) {
            if (i > 0) {
                prefix[i] = nums[i] * prefix[i - 1];
            }
            else {
                prefix[i] = nums[i];
            }
        }

        for(int i = n - 1 ; i >= 0 ; i--) {
            if (i < n - 1) {
                suffix[i] = suffix[i + 1] * nums[i]; 
            }
            else {
                suffix[i] = nums[i];
            }
        }

        int[] final1 = new int[n];

        for(int i = 0 ; i < n ; i++){
            if (i > 0 && i < n - 1) {
                final1[i] = prefix[i - 1] * suffix[i + 1];
            }
            else if (i == n - 1) {
                final1[i] = prefix[i - 1] * 1;
            }
            else {
                final1[i] = 1 * suffix[i + 1];
            }
        }

        return final1;
    }
}