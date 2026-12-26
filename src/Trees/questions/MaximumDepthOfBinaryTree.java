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
}
