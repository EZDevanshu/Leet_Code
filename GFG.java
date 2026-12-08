class GFG{
    public static void main(String[] args) {
        int arr[] = {9 , 2 , 2 , 3};
        int sumT = 0;
		
		for (int i = 0 ; i < arr.length ; i++) {
			sumT += arr[i];
		}
		int target = sumT / 2;
		
		int ans = getSub(arr , target);
		
        System.out.println(Math.abs(sumT - 2 * ans));
    }

    public static int getSub(int arr[], int sum) {
		int len = arr.length;
		boolean dp[][] = new boolean[len + 1][sum + 1];
		
		for (int i = 0; i <= len; i++) {
			dp[i][0] = true;
		}
		
		for (int j = 1; j <= sum; j++) {
			dp[0][j] = false;
		}
		
		for (int i = 1; i <= len; i++) {
			for (int j = 1; j <= sum; j++) {
				
				if (arr[i - 1] <= j) {
					dp[i][j] = dp[i - 1][j - arr[i - 1]] || dp[i - 1][j];
				} else {
					dp[i][j] = dp[i - 1][j];
				}
			}
		}
		
		for (int i = sum; i >= 0 ; i--) {
			if (dp[len][i]) {
				return i;
			}
		}
		return 0;
	}
}

