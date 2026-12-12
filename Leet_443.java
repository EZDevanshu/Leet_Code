import java.util.*;

// class Solution {
//     public int compress(char[] chars) {
//         StringBuilder sb = new StringBuilder();

//         int count = 1;

//         for(int i = 1 ; i <= chars.length ; i++){

//             if(i == chars.length || chars[i] != chars[i - 1]){
//                 sb.append(chars[i - 1]);

//                 if(count > 1){
//                     sb.append(count);
//                 }
//                 count = 1;
//             }
//             else{
//                 count++;
//             }
//         }
//         char[] compressed = sb.toString().toCharArray();
//         for(int i = 0 ; i < compressed.length ; i++){
//             chars[i] = compressed[i];
//         }
//         return compressed.length;
//     }
// }

// date : 10/12/2026
class Solution {
    public int compress(char[] arr) {
        int i = 0;

        if (arr.length <= 1) {
            return arr.length;
        }
        int j = 0 ;
        while (i < arr.length) {
            int count = 1;

            while (i < arr.length - 1 && arr[i] == arr[i + 1]) {
                count += 1;
                i += 1;
            }
            arr[j] = arr[i];
            j += 1;

            if (count > 1) {
                String str = String.valueOf(count);

                for(int x = 0 ; x < str.length() ; x++) {
                    arr[j] = str.charAt(x);
                    j++; 
                }
            }   
            i += 1;
        }
        return j; 
    }
}

class Leet_443 {
    public static void main(String[] args) {
        char[] chars = {'a','a','b','b','c','c','c'};

        Solution obj = new Solution();
        int ans = obj.compress(chars);

        System.out.println(ans);
    }
}

// revised @ 12/12/26


class Solution {
    public int compress(char[] arr) {
        int i = 0;
        int j = 0;
        while (j < arr.length) {
            arr[i++] = arr[j++];
            int count = 1;

            while (j < arr.length && arr[j] == arr[j - 1]) {
                count += 1;
                j += 1;
            }

            if (count > 1) {
                String str = String.valueOf(count);
                for (int x = 0 ; x < str.length() ; x++) {
                    arr[i++] = str.charAt(x);
                }
            } 
        }
        return i;
    }
}