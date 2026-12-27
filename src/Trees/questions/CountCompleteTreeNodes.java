package Trees.questions;

public class CountCompleteTreeNodes {
//    public int countNodes(TreeNode root) {
//        if(root == null){
//            return 0;
//        }
//        int leftCount = findLeftHeight(root);
//        int rightCount = findRightHeight(root);
//        if(leftCount != rightCount){
//            return (1 + countNodes(root.left) + countNodes(root.right));
//        }
//        return ((int)Math.pow(2, leftCount) -1);
//
//    }
//    private int findLeftHeight(TreeNode root){
//        int leftCount = 1;
//        while(root.left!= null){
//            leftCount++;
//            root = root.left;
//        }
//        return leftCount;
//    }
//
//    private int findRightHeight(TreeNode root){
//        int rightCount = 1;
//        while(root.right!= null){
//            rightCount++;
//            root = root.right;
//        }
//        return rightCount;
//    }
}
