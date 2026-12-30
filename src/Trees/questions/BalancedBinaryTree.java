package Trees.questions;

public class BalancedBinaryTree {
//    public boolean isBalanced(TreeNode root) {
//        return calculateHeight(root) != -1;
//    }
//    // we will calculate the the height of leftsubTree and rightSubTree for every node and if the diff
//    // comes more than 1 then i'll return -1
//    // if this function returns anything other than -1 then the tree is balanced
//    // we will use DFS
//    public int calculateHeight(TreeNode root){
//        if(root == null){
//            return 0;
//        }
//        int leftSubTreeHeight =calculateHeight(root.left);
//        int rightSubTreeHeight =calculateHeight(root.right);
//        // if any where in the left or right subtree the diff is greter than 1 then the tree will return -1
//        if( leftSubTreeHeight == -1 || rightSubTreeHeight == -1){
//            return -1;
//        }
//        // check diff for every node
//        if(Math.abs(rightSubTreeHeight - leftSubTreeHeight) > 1){
//            return -1;
//        }
//        return ( 1 + Math.max(rightSubTreeHeight, leftSubTreeHeight));
//    }
}
