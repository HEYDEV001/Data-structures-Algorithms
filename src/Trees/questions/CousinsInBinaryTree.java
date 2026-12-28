package Trees.questions;

public class CousinsInBinaryTree {
//    public boolean isCousins(TreeNode root, int x, int y) {
//        if(root == null){
//            return false;
//        }
//        Queue<TreeNode> queue = new LinkedList<>();
//        queue.offer(root);
//        // This calculate the whether how many out of x and y are present at same level as child
//        int childeAtSameLevelCount = 0;
//        while(!queue.isEmpty()){
//            int size = queue.size();
//            while(size > 0 ){
//                // This calculates how many of x and y are the child of the node
//                int sameParentCount = 0;
//                TreeNode node  = queue.poll();
//                if(node.left != null){
//                    if(node.left.val == x ||node.left.val == y){
//                        sameParentCount++;
//                        childeAtSameLevelCount++;
//                    }
//                    queue.offer(node.left);
//                }
//                if(node.right != null){
//                    // if child is found at the node then both the child and parent count increases at the same level
//                    if(node.right.val == x ||node.right.val == y){
//                        sameParentCount++;
//                        childeAtSameLevelCount++;
//                    }
//                    queue.offer(node.right);
//                }
//                // if the both childs are of same parent then they are not cousins
//                if(sameParentCount== 2){
//                    return false;
//                }
//                size--;
//            }
//            // if both the child are found as same level differnet parent's childs then they are cousins
//            if(childeAtSameLevelCount == 2){
//                return true;
//            }
//            // if one child is found at one level then they are not cousins
//            if(childeAtSameLevelCount == 1){
//                return false;
//            }
//        }
//        return false;
//
//    }
}
