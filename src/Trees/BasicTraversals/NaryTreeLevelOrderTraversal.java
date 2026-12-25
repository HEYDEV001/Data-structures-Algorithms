package Trees.BasicTraversals;

public class NaryTreeLevelOrderTraversal {
//    public List<List<Integer>> levelOrder(Node root) {
//        List<List<Integer>> list = new ArrayList<>();
//        if(root == null){
//            return list;
//        }
//        Queue<Node> queue = new LinkedList<>();
//        queue.offer(root);
//        while(!queue.isEmpty()){
//            int size  = queue.size();
//            List<Integer> levelList = new ArrayList<>();
//            while(size > 0){
//                Node node = queue.poll();
//                levelList.add(node.val);
//                for(Node child : node.children){
//                    if(child != null) {
//                        queue.offer(child);
//                    }
//                }
//                size--;
//            }
//            list.add(levelList);
//        }
//        return list;
//    }
}
