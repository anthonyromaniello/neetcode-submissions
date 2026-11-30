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
    public boolean isBalanced(TreeNode root) {
        if (root == null) return true;
        boolean balanced = false;

        int leftNodeHeight = maxHeight(root.left);
        int rightNodeHeight = maxHeight(root.right);
    
        int d = Math.abs(Math.abs(leftNodeHeight) - Math.abs(rightNodeHeight));

        balanced = isBalanced(root.left) && isBalanced(root.right) ? true : false;

        System.out.println(d);
        if (d <= 1 && balanced) return true;
        else return false;
    }

    public int maxHeight(TreeNode node) {
        if (node == null) return 0;

        return 1 + Math.max(maxHeight(node.left), maxHeight(node.right));

    }


}
