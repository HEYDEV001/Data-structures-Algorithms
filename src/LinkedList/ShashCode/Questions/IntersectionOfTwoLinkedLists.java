package LinkedList.ShashCode.Questions;

public class IntersectionOfTwoLinkedLists {

//    public Node findIntersection(Node head1, Node head2) {
//        Node l1 = head1;
//        Node l2 = head2;
//        Node result = new Node(-1);
//        Node temp = result;
//        HashMap<Integer, Integer> map = new HashMap<>();
//        while(l2 != null){
//            map.put(l2.data, map.getOrDefault(l2.data, 0)+1);
//            l2 = l2.next;
//        }
//        while(l1 != null){
//            if(map.getOrDefault(l1.data, 0) > 0){
//                temp.next = new Node(l1.data);
//                temp = temp.next;
//                map.put(l1.data, map.get(l1.data) -1);
//            }
//            l1 = l1.next;
//        }
//        Node temperory = result;
//        result = result.next;
//        temperory.next = null;
//
//        return result;
//    }
}
