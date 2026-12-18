// class Solution {
//     public int minEatingSpeed(int[] arr, int h) {
//         int low = 1 , high = 0 ;

//         // max of array
//         for(int a : arr){
//             high = Math.max(a, high);
//         }

//         int ans = high;

//         while (low <= high) {
//             int mid = low + (high - low) / 2; // calculate speed
//             long hours = 0;

//             for(int x : arr){
//                 hours += (x + mid - 1) / mid;
//             }

//             if(hours <= h){
//                 ans = mid;
//                 high = mid - 1;
//             }
//             else{
//                 low = mid + 1;
//             }
//         }
//         return ans;
//     }
// }

class Solution {
    public int minEatingSpeed(int[] arr, int h) {
        int max = 0;
        for(int i = 0 ; i < arr.length ; i++) {
            max = Math.max(max , arr[i]);
        }

        for (int k = 1 ; k <= max ; k++){

            int hour = 0;
            for(int pile : arr) {
                hour += Math.ceil((double) pile / k);
            }

            if (hour <= h) {
                return k;
            }
        }
        return max;
    }
}


class Leet_875{
     public static void main(String[] args) {
        int arr[] = {30,11,23,4,20};
        int h = 6;

        Solution obj = new Solution();
        int ans = obj.minEatingSpeed(arr , h);

        System.out.println(ans);
    }
}