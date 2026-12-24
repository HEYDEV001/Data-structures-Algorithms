package LinkedList.ShashCode.Questions;

public class SortList {

//    public ListNode sortList(ListNode head) {
//        return mergeSort(head);
//    }
//    public ListNode mergeSort(ListNode head){
//        if(head ==  null || head.next == null){
//            return head;
//        }
//        ListNode slow = head;
//        ListNode fast = head;
//        ListNode prev = null;
//        while(fast != null && fast.next != null){
//            prev = slow ;
//            slow = slow.next;
//            fast = fast.next.next;
//        }
//        prev.next = null;
//        ListNode left = mergeSort(head);
//        ListNode right = mergeSort(slow);
//        ListNode mergedList = merge(left, right);
//        return mergedList;
//    }
//
//    private ListNode merge(ListNode head1, ListNode head2){
//        ListNode ansNode = new ListNode(-1);
//        ListNode ansTail = ansNode;
//        while(head1 != null && head2 != null){
//            if(head1.val <= head2.val){
//                ansTail.next = head1;
//                head1 = head1.next;
//            }else{
//                ansTail.next = head2;
//                head2 = head2.next;
//            }
//            ansTail = ansTail.next;
//        }
//        while(head1 != null){
//            ansTail.next =head1;
//            head1 = head1.next;
//            ansTail = ansTail.next;
//        }
//        while(head2 != null){
//            ansTail.next = head2;
//            head2 = head2.next;
//            ansTail = ansTail.next;
//        }
//        ListNode temp = ansNode;
//        ansNode = ansNode.next;
//        temp.next = null;
//        return ansNode;
//    }
}
