class Solution {
    public int[][] generateMatrix(int n) {
        int top = 0; int bottom = n-1;
        int left = 0; int right = n-1;
        int nums =1;
        int ans[][] = new int[n][n];
        while(left<=right&&top<=bottom){
            for(int j=left;j<=right;j++){
                ans[top][j]=nums++;
            }
            top++;
            for(int i=top;i<=bottom;i++){
                ans[i][right]=nums++;
            }
            right--;
            for(int j=right;j>=left;j--){
                if(left<=right){
                ans[bottom][j]=nums++;
                }
            }
            bottom--;
            for(int i=bottom;i>=top;i--){
                if(top<=bottom){
                ans[i][left]=nums++;
                }
            }
            left++;
        }
        return ans;
    }
}