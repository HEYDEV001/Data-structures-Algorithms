package LinkedList.ShashCode.Questions;

public class SortLinkedListOf0s1s2s {
    public static void main(String[] args) {

    }
//    public Node segregate(Node head) {
//
//
//
//        // This was first approach but the input is tampered
//        // // code here
//        // int zeroCount = 0;
//        // int oneCount = 0;
//        // int twoCount  = 0 ;
//        // Node temp = head;
//        // while(temp != null){
//        //     if(temp.data == 0){
//        //         zeroCount++;
//        //     }else if(temp.data == 1){
//        //         oneCount++;
//        //     }else{
//        //         twoCount++;
//        //     }
//        // }
//
//        // temp = head;
//        // while(temp != null){
//        //     if(zeroCount>0){
//        //         temp.data = 0;
//        //         zeroCount--;
//        //     }else if(oneCount > 0){
//        //         temp.data = 1;
//        //         oneCount--;
//        //     }else if(twoCount > 0){
//        //         temp.data = 2;
//        //         twoCount--;
//        //     }
//        // }
//        // return head;
//    }


    // Main Approach
//    public Node segregate(Node head) {
//        Node zeroHead = new Node(-1);
//        Node zeroTail = zeroHead;
//        Node oneHead = new Node(-1);
//        Node oneTail = oneHead;
//        Node twoHead = new Node(-1);
//        Node twoTail = twoHead;
//        Node temp  = head;
//        while(temp != null){
//            Node nextNode = temp.next;
//            if(temp.data == 0){
//                temp.next = null;
//                zeroTail.next = temp;
//                zeroTail = zeroTail.next;
//            }else if(temp.data == 1){
//                temp.next = null;
//                oneTail.next = temp;
//                oneTail = oneTail.next;
//            }else{
//                temp.next = null;
//                twoTail.next = temp;
//                twoTail = twoTail.next;
//            }
//            temp = nextNode;
//        }
//        if(oneHead.next == null){
//            zeroTail.next = twoHead.next;
//        }else{
//            zeroTail.next = oneHead.next;
//            oneTail.next = twoHead.next;
//        }
//        oneHead.next = null;
//        twoHead.next = null;
//        Node temperory = zeroHead;
//        zeroHead = zeroHead.next;
//        temperory.next = null;
//        return zeroHead;
//    }
}
