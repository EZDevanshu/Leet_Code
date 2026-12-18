// class Solution {
//     public static boolean searchMatrix(int[][] matrix, int target) {
//         int r = 0 ;
// 		int c = matrix.length - 1 ;

// 		while(r < matrix.length && c >= 0){
// 			if(matrix[r][c] == target){
// 				return true;
// 			}
// 			if(matrix[r][c] < target){
// 				r++ ;
// 			}else{
// 				c--;
// 			}
// 		}
// 		return false;
// 	}
//  }


 class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
		int r = matrix.length;
		int c = matrix[0].length;
        for(int i = 0; i < r ; i++){
			for (int j = 0 ; j < c ; j++) {
				if (matrix[i][j] == target) {
					return true;
				}
			}
		}
		return false;
    }
}
public class Leet_74{
	public static void main(String[] args) {
		int [][] arr = {
					{1,2,4,5},
					{15,20,25,30},
					{35,22,45,50},
					{55,60,65,70}
		};
		int target = 68;
		Solution sol = new Solution();
		System.out.println(sol.searchMatrix(arr, target));
	}
}
