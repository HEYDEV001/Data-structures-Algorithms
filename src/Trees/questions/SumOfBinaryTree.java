package Trees.questions;

public class SumOfBinaryTree {
//    static int sumBT(Node root) {
        // code here
        // This is using DFS
        // Stack<Node> stack = new Stack<>();
        // stack.push(root);
        // int result = 0;
        // while(!stack.isEmpty()){
        //     Node node = stack.pop();
        //     result+=node.data;
        //     if(node.right != null){
        //         stack.push(node.right);
        //     }
        //     if(node.left!= null){
        //         stack.push(node.left);
        //     }
        // }
        // return result;
//        }

    //    static int sumBT(Node root) {
    // // Now we will use BFS
    // Queue<Node> queue = new LinkedList<>();
    // queue.offer(root);
    // int result = 0;
    // while(!queue.isEmpty()){
    //     Node node = queue.poll();
    //     result+=node.data;
    //     if(node.left != null){
    //         queue.offer(node.left);
    //     }
    //     if(node.right != null){
    //         queue.offer(node.right);
    //     }
    // }
    // return result;
//        }


    // Using Recursion
    //    static int sumBT(Node root) {
//    if(root== null){
//        return 0;
//    }
//    int leftTreeValue = sumBT(root.left) ;
//    int rightTreeValue = sumBT(root.right) ;
//        return (root.data + leftTreeValue + rightTreeValue);
//        }
}
