package Trees.questions;

public class diameterOfNaryTree {
    // This is Leet 1522. Diameter of N-ary Tree (faceBook Question)
    // public int diameterOfNaryTree(TreeNode root) {
    //     int[] diameter = new int[1];
    //     calculate(root, diameter);
    //     return diameter[0];
    // }
    // private int calculate(TreeNode root, int[] diameter){
    //     if(root == null){
    //         return 0;
    //     }
    // Here h1 would be the height of the longest substree of the node
    // and h2 would be the height of second longest subtree of that node
    // These two combined will form the longest path (Diameter)
    // This would be checked for all the nodes of the N-ary tree
    //     int h1 = 0 ;
    //     int h2 = 0 ;
    //     int h = 0;
    //     for(TreeNode child : root.children){
    //         h = calculate(child, diameter);
    // This is the assignment of the height
    //         if(h > h1){
    //             h2 = h1 ;
    //             h1 = h ;
    //         }else if(h > h2){
    //             h2 = h;
    //         }
    //     }
    //     diameter[0] = Math.max(diameter[0], (h1 + h2));
    //     return (1 + h1);
    // }
}
