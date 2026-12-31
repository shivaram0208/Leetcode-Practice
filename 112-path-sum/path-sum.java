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
 class Pair
 {
    TreeNode node;
    int sum;
    public Pair(TreeNode node, int sum)
    {
        this.node = node;
        this.sum = sum;
    }
 }
class Solution {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root == null)
            return false;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, root.val));
        while(!q.isEmpty())
        {
            Pair p = q.poll();
            TreeNode node = p.node;
            int sum = p.sum;
            if(node.left == null && node.right == null)
            {
                if(sum == targetSum)
                    return true;
                else
                    continue;
            }
            if(node.left != null)
            {
                q.add(new Pair(node.left, sum + node.left.val));
            }
            if(node.right != null)
            {
                q.add(new Pair(node.right, sum + node.right.val));
            }
        }
        return false;
    }
}