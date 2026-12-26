package Trees.questions;

public class ConstructBinaryTreeFromInOrderAndPostOrderTraversal {

//    public TreeNode buildTree(int[] inorder, int[] postorder) {
//        HashMap<Integer, Integer> indexMap = new HashMap<>();
//        for(int i = 0 ; i < inorder.length;i++){
//            indexMap.put(inorder[i], i);
//        }
//        int n = postorder.length-1;
//        int m = inorder.length-1;
//        TreeNode root = construct(postorder, inorder,indexMap, 0, n , 0 , m);
//        return root;
//    }
//    private TreeNode construct(int[] postorder, int[] inorder,HashMap<Integer, Integer> indexMap, int postIndexStart, int postIndexEnd, int inIndexStart, int inIndexEnd){
//        // Base Case
//        if(postIndexStart > postIndexEnd || inIndexStart > inIndexEnd){
//            return null;
//        }
//        int rootData = postorder[postIndexEnd];
//        TreeNode root = new TreeNode(rootData);
//        int rootIndex = indexMap.get(rootData);
//        int leftTreeSize = rootIndex - inIndexStart;
//        root.left = construct(postorder, inorder,indexMap, postIndexStart, postIndexStart+leftTreeSize-1, inIndexStart , rootIndex-1);
//        root.right = construct(postorder, inorder,indexMap, postIndexStart+leftTreeSize, postIndexEnd-1 , rootIndex+1 , inIndexEnd);
//        return root;
//
//    }
}
