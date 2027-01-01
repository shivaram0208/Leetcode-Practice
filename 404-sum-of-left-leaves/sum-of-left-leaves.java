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
    boolean left_check;
    public Pair(TreeNode node, boolean left_check)
    {
        this.node = node;
        this.left_check = left_check;
    }
}
class Solution {
    public int sumOfLeftLeaves(TreeNode root) {
        int sum = 0;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, false));
        while(!q.isEmpty())
        {
            Pair p = q.poll();
            TreeNode node = p.node;
            boolean check = p.left_check;
            if(check)
            {
                if(node.left == null && node.right == null)
                {
                    sum += node.val;
                    continue;
                }
            }
            if(node.left != null)
            {
                q.add(new Pair(node.left, true));
            }
            if(node.right != null)
            {
                q.add(new Pair(node.right, false));
            }
        }
        return sum;
    }
}