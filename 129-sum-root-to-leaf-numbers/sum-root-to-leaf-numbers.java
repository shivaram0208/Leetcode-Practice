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
    public int sumNumbers(TreeNode root) {
        if(root == null)
            return 0;
        ArrayList<String> list = new ArrayList<>();
        Queue<Pair> q = new LinkedList<>();
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(root.val));
        q.add(new Pair(root, sb));
        while(!q.isEmpty())
        {
            int size = q.size();
            for(int i = 0; i < size; i++)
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
                    StringBuilder str1 = new StringBuilder(str);
                    str1.append(String.valueOf(node.left.val));
                    q.add(new Pair(node.left, str1));
                }
                if(node.right != null)
                {
                    StringBuilder str2 = new StringBuilder(str);
                    str2.append(String.valueOf(node.right.val));
                    q.add(new Pair(node.right, str2));
                }
            }
        }
        int tot = 0;
        for(int i = 0; i < list.size(); i++)
        {
            tot += (Integer.parseInt(list.get(i)));
        }
        return tot;
    }
}