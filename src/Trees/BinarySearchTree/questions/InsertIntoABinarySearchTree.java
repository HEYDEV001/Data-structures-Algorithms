package Trees.BinarySearchTree.questions;

public class InsertIntoABinarySearchTree {


    // public TreeNode insertIntoBST(TreeNode root, int val) {
    //     // If Root null
    //     if(root== null){
    //         root = new TreeNode(val);
    //         return root;
    //     }
    //     TreeNode temp = root;
    //     while(temp!= null){
    //         if(val<temp.val){
    //             // Left sub tree
    //             if(temp.left == null){
    //                 temp.left = new TreeNode(val);
    //                 break;
    //             }else{
    //                 temp = temp.left;
    //             }
    //         }
    //         if(val>temp.val){
    //             // Left sub tree
    //             if(temp.right == null){
    //                 temp.right = new TreeNode(val);
    //                 break;
    //             }else{
    //                 temp = temp.right;
    //             }
    //         }
    //     }
    //     return root;

    // }




//    public TreeNode insertIntoBST(TreeNode root, int val) {
//        // If Root null
//        if(root== null){
//            root = new TreeNode(val);
//            return root;
//        }
//        if(val<root.val){
//            root.left = insertIntoBST(root.left, val);
//        }else{
//            root.right = insertIntoBST(root.right, val);
//        }
//        return root;
//
//    }
}
