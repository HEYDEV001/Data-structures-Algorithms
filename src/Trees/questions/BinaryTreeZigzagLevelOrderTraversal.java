package Trees.questions;

public class BinaryTreeZigzagLevelOrderTraversal {
//    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
//        List<List<Integer>> res = new LinkedList<>();
//        if(root == null){
//            return res;
//        }
//        Queue<TreeNode> queue = new LinkedList<>();
//        queue.offer(root);
//        int level =0 ;
//        while(!queue.isEmpty()){
//            int size = queue.size();
//            List<Integer> list = new ArrayList<>();
//            while(size > 0){
//                TreeNode node = queue.poll();
//                // This is the how we are inserting the elements in the sub lists
//                if(level % 2 ==0){
//                    list.add(node.val);
//                }else{
//                    // reverse in case of odd level
//                    list.addFirst(node.val);
//                }
//
//                if(node.left != null){
//                    queue.offer(node.left);
//                }
//                if(node.right!= null){
//                    queue.offer(node.right);
//                }
//                size--;
//                if(size==0){
//                    level++;
//                }
//            }
//
//            res.add(list);
//        }
//        return res;
//    }
}
