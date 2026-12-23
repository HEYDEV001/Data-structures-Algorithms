package Trees;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BinaryTree {
    public static void main(String[] args) {

    }
    public ArrayList<Integer> BFS(TreeNode<Integer> root) {
        ArrayList<Integer> list = new ArrayList<>();
        Queue<TreeNode<Integer>> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            TreeNode<Integer> node = queue.poll();
            list.add(node.data);
            if(node.left!=null){
                queue.offer(node.left);
            }
            if(node.right!= null){
                queue.offer(node.right);
            }
        }
        return list;
    }
}
class TreeNode<T>{
    TreeNode<T> left;
    TreeNode<T> right;
    T data;

    public TreeNode( T data) {
        this.left = null;
        this.right = null;
        this.data = data;
    }
}
