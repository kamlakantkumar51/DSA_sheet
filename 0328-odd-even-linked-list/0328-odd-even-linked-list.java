class Solution {
    public ListNode oddEvenList(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        ListNode odd = head;
        ListNode even = head.next;
        ListNode evennode = even;
        while(even != null && even.next!= null){
            //add even after odd
            odd.next = even.next;
            odd = odd.next;
            //add odd after even
            even.next = odd.next;
            even = even.next;
        }
        odd.next = evennode;
        return head;
    }
}