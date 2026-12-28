package Trees.questions.ViewsQuestions;

public class BinaryTreeRightSideView {
//    public List<Integer> rightSideView(TreeNode root) {
//
//        List<Integer> res = new LinkedList<>();
//        if(root == null){
//            return res;
//        }
//        Queue<TreeNode> queue = new LinkedList<>();
//        queue.offer(root);
//        while(!queue.isEmpty()){
//            int size = queue.size();
//
//            // we can use for loop also
//            for(int i =0 ; i < size ; i++){
//                TreeNode node  = queue.poll();
//                // This will add the last node of the level because for the last node in level order traversal the last node comes when the i reaches the size -1
//                if(i== size-1){
//                    res.add(node.val);
//                }
//                if(node.left != null){
//                    queue.offer(node.left);
//                }
//                if(node.right != null){
//                    queue.offer(node.right);
//                }
//
//            }
//        }
//        return res;
//    }

//    public List<Integer> rightSideView(TreeNode root) {
//
//        List<Integer> res = new LinkedList<>();
//        if(root == null){
//            return res;
//        }
//        Queue<TreeNode> queue = new LinkedList<>();
//        queue.offer(root);
//        while(!queue.isEmpty()){
//            int size = queue.size();
//             while(size > 0 ){
//                 TreeNode node  = queue.poll();
//                 // This will add the last node of the level because for the last node in level order traversal the size of the queue becomes 1
//                 if(size == 1){
//                     res.add(node.val);
//                 }
//                 if(node.left != null){
//                     queue.offer(node.left);
//                 }
//                 if(node.right != null){
//                     queue.offer(node.right);
//                 }
//                 size--;
//             }
//        }
//        return res;
//    }
}
