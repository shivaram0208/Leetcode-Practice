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
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>> list = new ArrayList<>();
        if(root == null)
            return list;
        list.add(new ArrayList<>());
        list.get(0).add(root.val);
        List<Integer> col = new ArrayList<>();
        col.add(0);
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        Queue<Integer> q1 = new LinkedList<>(); // Used to get the j value
        q1.add(0);
        while(!q.isEmpty())
        {
            Map<Integer, Integer> map = new HashMap<>();
            int size = q.size();
            for(int k = 0; k < size; k++)
            {
                TreeNode node = q.poll();
                int j = q1.poll();
                if(node.left != null)
                {
                    int c = j - 1;
                    q.add(node.left);
                    q1.add(c);
                    boolean created_now = false;
                    if(!(col.contains(c)))
                    {
                        created_now = true;
                        col.add(c);
                        Collections.sort(col);
                    }
                    int idx = col.indexOf(c);
                    if(created_now)
                        list.add(idx, new ArrayList<>());
                    list.get(idx).add(node.left.val);
                    map.put(c, map.getOrDefault(c, 0) + 1);
                }
                if(node.right != null)
                {
                    int c = j + 1;
                    q.add(node.right);
                    q1.add(c);
                    boolean created_now = false;
                    if(!(col.contains(c)))
                    {
                        created_now = true;
                        col.add(c);
                        Collections.sort(col);
                    }
                    int idx = col.indexOf(c);
                    if(created_now)
                        list.add(idx, new ArrayList<>());
                    list.get(idx).add(node.right.val);
                    map.put(c, map.getOrDefault(c, 0) + 1);
                }
                for(int c : map.keySet())
                {
                    int idx = col.indexOf(c);
                    int n = list.get(idx).size();
                    int count = map.get(c);
                    Collections.sort(list.get(idx).subList(n - count, n));
                }
            }
        }
        return list;
    }
}