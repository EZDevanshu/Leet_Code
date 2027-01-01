/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        // brute force... 
        // for(int i = 1 ; i < n + 1 ; i++) {
        //     if(isBadVersion(i)) {
        //         return i;
        //     }
        // }


        int s = 1 ; 
        int e = n;

        while(s <= e) {
            int mid = (int)(s + (e - s) / 2);

            if(isBadVersion(mid)) {
                e = mid - 1;
            }
            else {
                s = mid + 1;
            }
            
        }
        return s;
    }
}