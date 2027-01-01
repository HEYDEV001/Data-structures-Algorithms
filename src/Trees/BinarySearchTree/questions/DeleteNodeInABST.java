package Trees.BinarySearchTree.questions;

public class DeleteNodeInABST {
//    public TreeNode deleteNode(TreeNode root, int key) {
//        if(root == null){
//            return root;
//        }
//        if(key < root.val){
//            root.left = deleteNode(root.left, key);
//        }else if(key >root.val){
//            root.right = deleteNode(root.right, key);
//        }else{
//            // root.val == key
//            // Leaf Node
//            if(root.left == null && root.right == null){
//                return null;
//            }
//            // Single child node parent
//            if(root.left == null){
//                return root.right;
//            }else if(root.right == null){
//                return root.left;
//            }else{
//                // find inoreder predessor
//                 TreeNode node = findPredessor(root.left);
//                // replace the root val with the predessor one
//                root.val = node.val;
//                // Delete the predessor after being promoted to root
//                 root.left =  deleteNode(root.left, node.val);
//
//            }
//
//        }
//        return root;
//
//    }
//
//    private TreeNode findPredessor(TreeNode node){
//        while(node.right!=null){
//            node = node.right;
//        }
//        return node;
//    }
}
