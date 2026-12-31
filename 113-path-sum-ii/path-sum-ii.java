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
    ArrayList<Integer> list;
    public Pair(TreeNode node, ArrayList<Integer> list)
    {
        this.node = node;
        this.list = list;
    }
}
class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> res = new ArrayList<>();
        if(root == null)
            return res;
        Queue<Pair> q = new LinkedList<>();
        ArrayList<Integer> list = new ArrayList<>();
        list.add(root.val);
        q.add(new Pair(root, list));
        while(!q.isEmpty())
        {
            Pair p = q.poll();
            TreeNode node = p.node;
            ArrayList<Integer> l = new ArrayList<>(p.list);
            if(node.left == null && node.right == null)
            {
                int sum = 0;
                for(int a : l)
                {
                    sum += a;
                }
                if(sum == targetSum)
                    res.add(l);
                else
                    continue;
            }
            if(node.left != null)
            {
                ArrayList<Integer> l_list = new ArrayList<>(l);
                l_list.add(node.left.val);
                q.add(new Pair(node.left, l_list));
            }
            if(node.right != null)
            {
                ArrayList<Integer> r_list = new ArrayList<>(l);
                r_list.add(node.right.val);
                q.add(new Pair(node.right, r_list));
            }
        }
        return res;
    }
}