import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        for(int i = 0 ; i < nums.length ; i++){

            if(i > 0 && nums[i] == nums[i - 1]){
                continue;
            }

            int right = nums.length - 1;
            int left = i + 1;

            while(left < right){

                if(nums[i] + nums[left] + nums[right] == 0){
                    result.add(Arrays.asList(nums[i] , nums[left] , nums[right]));

                    while(left < right && nums[right] == nums[right - 1]){
                        right--;
                    }

                    while(left < right && nums[left] == nums[left + 1]){
                        left++;
                    }

                    right--;
                    left++;
                }
                else if(nums[i] + nums[left] + nums[right] < 0){
                    left++;
                }
                else{
                    right--;
                }
            }
        }

        return result;
    }
}

// new version of 3sum implemented using 2 sum technique  Date : 12/12/26

class Solution {
    public List<List<Integer>> threeSum(int[] arr) {
        Arrays.sort(arr);
        Set<List<Integer>> result = new HashSet<>();

        for(int i = 0; i < arr.length - 2 ; i++) {
            int target = arr[i];
            int l = i + 1;
            int r = arr.length - 1;

            while (l < r) {
                int ans = arr[l] + arr[r] + target;

                if (ans == 0) {
                    result.add(Arrays.asList(target , arr[l] , arr[r]));
                    l += 1;
                    r -= 1;
                }
                else if (ans < 0) {
                    l += 1;
                }
                else {
                    r -= 1;
                }
            }
        }
        return new ArrayList<>(result);
    }
}