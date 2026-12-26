package Trees.questions;

public class MaximumDepthOfBinaryTree {

    // Iterative method
    // public int maxDepth(TreeNode root) {

    //     // This is Using BFS
    //     if(root == null){
    //         return 0;
    //     }
    //     Queue<TreeNode> queue = new LinkedList<>();
    //     queue.offer(root);
    //     int levels = 0;
    //     //Level By traversal
    //     while(!queue.isEmpty()){
    //         int size = queue.size();
    //         while(size>0){
    //         TreeNode node = queue.poll();
    //         if(node.left!= null){
    //              queue.offer(node.left);
    //         }
    //         if(node.right!= null){
    //              queue.offer(node.right);
    //         }
    //         size--;
    //         }
    //         if(!queue.isEmpty()){
    //         levels++;
    //         }
    //     }
    //     return (levels+1);
    // }



//    public int maxDepth(TreeNode root) {
//        // This is using postOrderTraversal(DFS)
//        if(root == null){
//            return 0;
//        }
//        // first calculate height of left tree
//        int leftHeight = maxDepth(root.left) ;
//        // Then calculate height of right tree
//        int rightHeight = maxDepth(root.right);
//        // the total height is 1 + max(leftTreeHeight, rightTreeHeight)
//        return (1 + Math.max(leftHeight, rightHeight));
//    }
}
