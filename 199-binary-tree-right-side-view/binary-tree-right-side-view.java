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
    int idx;
    public Pair(TreeNode node, int idx)
    {
        this.node = node;
        this.idx = idx;
    }
 }
class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        if(root == null)
            return list;
        Map<Integer, Integer> map = new HashMap<>();
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));
        while(!q.isEmpty())
        {
            Pair p = q.poll();
            TreeNode node = p.node;
            int idx = p.idx;
            map.put(idx, node.val);
            if(node.left != null)
            {
                q.add(new Pair(node.left, idx + 1));
            }
            if(node.right != null)
            {
                q.add(new Pair(node.right, idx + 1));
            }
        }
        for(Map.Entry<Integer, Integer> m : map.entrySet())
        {
            list.add(m.getValue());
        }
        return list;
    }
}