package LinkedList.ShashCode.Questions;

public class InsertionSortList {

//    public ListNode insertionSortList(ListNode head) {
//        ListNode temp = head.next;
//        ListNode sortedTail = head;
//        while(temp != null){
//            if(temp.val >= sortedTail.val){
//                sortedTail = temp;
//                temp = temp.next;
//                continue;
//            }
//            sortedTail.next = temp.next;
//            ListNode prev = null;
//            ListNode tempNode = head;
//            while(tempNode != sortedTail.next && temp.val > tempNode.val){
//                prev = tempNode;
//                tempNode = tempNode.next;
//            }
//            if(prev == null){
//                temp.next = head;
//                head = temp;
//            }else{
//                temp.next = prev.next;
//                prev.next = temp;
//            }
//            temp = sortedTail.next;
//        }
//        return head;
//    }
}
