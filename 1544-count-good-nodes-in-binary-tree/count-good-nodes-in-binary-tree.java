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
    int max;
    public Pair(TreeNode node, int max)
    {
        this.node = node;
        this.max = max;
    }
 }
class Solution {
    public int goodNodes(TreeNode root) {
        int count = 0;
        if(root == null)
            return count;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, root.val));
        while(!q.isEmpty())
        {
            Pair p = q.poll();
            TreeNode node = p.node;
            int max = p.max;
            int node_val = node.val;
            if(node_val >= max)
                count++;
            if(node.left == null && node.right == null)
                continue;
            if(node.left != null)
            {
                q.add(new Pair(node.left, Math.max(max, node.left.val)));
            }
            if(node.right != null)
            {
                q.add(new Pair(node.right, Math.max(max, node.right.val)));
            }
        }
        return count;
    }
}