package Trees.questions.ViewsQuestions;

public class TreeBoundaryTraversal {
//    public ArrayList<Integer> boundaryTraversal(Node root) {
//        // code here
//        ArrayList<Integer> res = new ArrayList<>();
//        // if the root is leaf node then it will be added two times in the lest this check prevents that
//        if(!isLeaf(root)){
//            res.add(root.data);
//        }
//        insertLeftNodes(res,root);
//        insertLeafNodes(res,root);
//        insertRightNodes(res,root);
//        return res;
//    }
//    public boolean isLeaf(Node node){
//        return ((node.left == null) && (node.right == null));
//    }
//    // move to left nodes and add to result if the node is not leaf node
//    // if node.left == null then only move to right;
//    public void insertLeftNodes(ArrayList<Integer> res, Node root){
//        Node leftNode = root.left;
//        while(leftNode!= null){
//            if(isLeaf(leftNode)){
//                break;
//            }
//            res.add(leftNode.data);
//            if(leftNode.left!= null){
//                leftNode = leftNode.left;
//            }else{
//                leftNode = leftNode.right;
//            }
//        }
//    }
//    // move to right nodes and add to result if the node is not leaf node
//    // if node.right == null then only move to left;
//    public void insertRightNodes(ArrayList<Integer> res, Node root){
//
//        Node rightNode = root.right;
//        Stack<Integer> stack  = new Stack<>();
//        while(rightNode!= null){
//            if(isLeaf(rightNode)){
//                break;
//            }
//            stack.push(rightNode.data);
//            if(rightNode.right!= null){
//                rightNode = rightNode.right;
//            }else{
//                rightNode = rightNode.left;
//            }
//        }
//        while(!stack.isEmpty()){
//            res.add(stack.pop());
//        }
//
//    }
//    // Apply dfs to visit every leaf node and add its value to result if the node is leaf node
//    public void insertLeafNodes(ArrayList<Integer> res, Node root){
//        Stack<Node> stack  = new Stack<>();
//        stack.push(root);
//        while(!stack.isEmpty()){
//            Node node  = stack.pop();
//            if(isLeaf(node)){
//                res.add(node.data);
//            }
//            if(node.right!= null){
//                stack.push(node.right);
//            }
//            if(node.left!= null){
//                stack.push(node.left);
//            }
//
//        }
//    }
}
