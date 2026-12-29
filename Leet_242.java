// class Solution {
//     public boolean isAnagram(String s, String t) {
//         if(s.length() != t.length()){
//             return false;
//         }
//         int[] count = new int[26];

//         for(int i = 0 ; i < s.length() ; i++){
//             char ch = s.charAt(i);
//             count[ch - 'a']++;
//         }
//         for(int j = 0 ; j < t.length() ; j++){
//             char ch = t.charAt(j);
//             count[ch - 'a']--;
//         }

//         for(int k = 0 ; k < count.length ; k++){
//             if(count[k] > 0){
//                 return false;
//             }
//         }
//         return true;
//     }
// }


class Solution {
    public boolean isAnagram(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }

        Map<Character , Integer> mp1 = new HashMap<>();

        for(int i = 00 ; i < s1.length() ; i++) {
            mp1.put(s1.charAt(i) , mp1.getOrDefault(s1.charAt(i) , 0) + 1);
        }

        Map<Character , Integer> mp2 = new HashMap<>();

        for (int j = 0 ; j < s2.length() ; j++) {
            mp2.put(s2.charAt(j) , mp2.getOrDefault(s2.charAt(j) , 0) +1);
        }

        if(mp1.equals(mp2)) {
            return true;
        }
        return false;
    }
}

class Leet_242{
    public static void main(String[] args) {
        
    }
}