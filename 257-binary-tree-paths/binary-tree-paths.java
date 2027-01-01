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
    StringBuilder sb;
    public Pair(TreeNode node, StringBuilder sb)
    {
        this.node = node;
        this.sb = sb;
    }
}
class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> list = new ArrayList<>();
        Queue<Pair> q = new LinkedList<>();
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(root.val));
        q.add(new Pair(root, sb));
        while(!q.isEmpty())
        {
            Pair p = q.poll();
            TreeNode node = p.node;
            StringBuilder str = p.sb;
            if(node.left == null && node.right == null)
            {
                list.add(str.toString());
                continue;
            }
            if(node.left != null)
            {
                StringBuilder left_sb = new StringBuilder(str);
                left_sb.append("->");
                left_sb.append(String.valueOf(node.left.val));
                q.add(new Pair(node.left, left_sb));
            }
            if(node.right != null)
            {
                StringBuilder right_sb = new StringBuilder(str);
                right_sb.append("->");
                right_sb.append(String.valueOf(node.right.val));
                q.add(new Pair(node.right, right_sb));
            }
        }
        return list;
    }
}