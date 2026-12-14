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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if(root == null) return res;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()) {
            int size = q.size();
            TreeNode toAdd = q.peek();
            for(int i=0; i < size; i++) {
                TreeNode cur = q.poll();
                if(cur != null) {
                    toAdd = cur;
                    q.offer(cur.left);
                    q.offer(cur.right);
                }
            }
            if(toAdd != null) res.add(toAdd.val);
        }
        return res;
    }
}
