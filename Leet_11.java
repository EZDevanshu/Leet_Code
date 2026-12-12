class Solution {
    public int maxArea(int[] arr) {

        int maxArea = 0 ;
        int left = 0 , right = arr.length - 1;

        while(left < right){
            
            int h = Math.min(arr[left] , arr[right]);
            int w = right - left;
            int area = h * w;

            maxArea = Math.max(maxArea , area);
            if(arr[left] < arr[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return maxArea;
    }
}

class Leet_11{
    public static void main(String[] args) {
        
    }
}


// i did today this code date : 12/12/26

class Solution {
    public int maxArea(int[] arr) {

        int maxWater = 0;
        int l = 0 ;
        int r = arr.length - 1;

        while (l < r) {
            int min = Math.min(arr[r] , arr[l]);
            int curWater = min * (r - l);

            if (arr[r] < arr[l]) {
                r -= 1;
            }
            else if (arr[l] < arr[r]) {
                l += 1;
            }
            else {
                r -= 1;
                l += 1;
            }
            maxWater = Math.max(maxWater , curWater);
        } 
        return maxWater;
    }
}