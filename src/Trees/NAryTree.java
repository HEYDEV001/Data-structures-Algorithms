
package Trees;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
public class NAryTree {
    public static void main(String[] args) {

    }
    public ArrayList<Integer> BFS(Node<Integer> root) {
        ArrayList<Integer> list = new ArrayList<>();
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            Node<Integer> node = queue.poll();
            list.add(node.data);
            for(Node<Integer> child : node.children){
                if(child != null) {
                    queue.offer(child);
                }
            }
        }
        return list;
    }
    class Node<T>{
        ArrayList<Node<T>> children;
        T data;

        public Node(T data) {
            this.data = data;
            children = new ArrayList<>();
        }
    }
}



