package Trees.questions;

public class ConstructBinaryTreeFromInOrderAndPreOrderTraversal {

//
//    public TreeNode buildTree(int[] preorder, int[] inorder) {
//        HashMap<Integer, Integer> indexMap = new HashMap<>();
//        for(int i = 0 ; i < inorder.length;i++){
//            indexMap.put(inorder[i], i);
//        }
//        int n = preorder.length-1;
//        int m = inorder.length-1;
//        TreeNode root = construct(preorder, inorder,indexMap, 0, n , 0 , m);
//        return root;
//    }
//    private TreeNode construct(int[] preorder, int[] inorder,HashMap<Integer, Integer> indexMap, int preIndexStart, int preIndexEnd, int inIndexStart, int inIndexEnd){
//        // Base Case
//        if(preIndexStart > preIndexEnd || inIndexStart > inIndexEnd){
//            return null;
//        }
//        int rootData = preorder[preIndexStart];
//        TreeNode root = new TreeNode(rootData);
//        int rootIndex = indexMap.get(rootData);
//        int leftTreeSize = rootIndex - inIndexStart;
//        root.left = construct(preorder, inorder,indexMap, preIndexStart+1, preIndexStart+leftTreeSize, inIndexStart , rootIndex-1);
//        root.right = construct(preorder, inorder,indexMap, preIndexStart+leftTreeSize+1, preIndexEnd , rootIndex+1 , inIndexEnd);
//        return root;
//
//    }
}
