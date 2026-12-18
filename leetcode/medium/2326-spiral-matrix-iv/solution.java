/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[][] spiralMatrix(int m, int n, ListNode head) {
        int ans[][] = new int[m][n];
        for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            ans[i][j] = -1;
        }
    }
        int top = 0; int bottom = m-1;
        int left = 0; int right = n-1;
        while(left<=right&&top<=bottom&&head!=null){
            for(int j=left;j<=right&&head!=null;j++){
                ans[top][j] = head.val;
                head = head.next;
            }
            top++;
            for(int i=top;i<=bottom&&head!=null;i++){
                ans[i][right]=head.val;
                head = head.next;
            }
            right--;
            for(int j=right;j>=left&&head!=null;j--){
                if(left<=right){
                ans[bottom][j]=head.val;
                head = head.next;
                }
            }
            bottom--;
            for(int i=bottom;i>=top&&head!=null;i--){
                if(top<=bottom){
                ans[i][left]=head.val;
                head = head.next;
                }
            }
            left++;
        }
        return ans;
    }
}