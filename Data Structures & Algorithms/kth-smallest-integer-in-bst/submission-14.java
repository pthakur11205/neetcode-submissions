/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    private int res;
    private int count;
    public int kthSmallest(TreeNode root, int k) {
        res = root.val;
        count = k;
        dfs(root);
        return res;
    }

    private void dfs(TreeNode root) {
        if(root==null || count==0) return;
        dfs(root.left);
        count--;
        if(count==0) {
            res=root.val;
            return;
        }
        dfs(root.right);
    }
}
