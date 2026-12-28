package Trees.BinarySearchTree;

import java.util.ArrayList;

public class BinarySearchTree {
    public static void main(String[] args) {
        int[] arr = {9, 8, 4, 6, 11, 15, 7, 19, 10};
        TreeNode root =constructBST(arr);
        ArrayList<Integer> list = new ArrayList<>();
        inorderTraversal(root, list);
        System.out.println(list);

    }
    public static ArrayList<Integer> inorderTraversal(TreeNode root, ArrayList<Integer> res) {
        if(root==null){
            return res;
        }
        inorderTraversal(root.left, res);
        res.add(root.val);
        inorderTraversal(root.right, res);
        return res;
    }

    public static TreeNode constructBST(int[] nodes) {
        TreeNode root  = null;
        for (int i = 0; i < nodes.length; i++) {
            root = insertIntoBST(root, nodes[i]);
        }
        return root;
    }

    public static TreeNode insertIntoBST(TreeNode root, int val) {
        // If Root null
        if(root== null){
            root = new TreeNode(val);
            return root;
        }
        if(val<root.val){
            root.left = insertIntoBST(root.left, val);
        }else{
            root.right = insertIntoBST(root.right, val);
        }
        return root;

    }
}
class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode() {}
      TreeNode(int val) { this.val = val; }
      TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
          this.left = left;
          this.right = right;
      }
  }

