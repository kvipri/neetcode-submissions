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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if( root == null ){
            return "";
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        StringBuilder sb = new StringBuilder();

        while(!q.isEmpty()){
            TreeNode node = q.poll();

            if(node == null){
                sb.append("null,");
                continue;
            }
            sb.append(node.val).append(",");

            q.offer(node.left);
            q.offer(node.right);
        }
        return sb.toString();
        
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data == null || data.isEmpty()) return null;

        String[] val = data.split(",");

        TreeNode root = new TreeNode(Integer.parseInt(val[0]));

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        int i =1;

        while(!q.isEmpty()){
            TreeNode node = q.poll();

            if(!val[i].equals("null")){
                TreeNode left = new TreeNode(Integer.parseInt(val[i]));
                node.left = left ;
                q.offer(left);
            }
            i ++;

            if(!val[i].equals("null")){
                TreeNode right = new TreeNode(Integer.parseInt(val[i]));
                node.right = right ;
                q.offer(right);
            }
            i ++;
        }

        return root;
    }
}
