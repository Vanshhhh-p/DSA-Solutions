/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    // static ListNode reverse (ListNode head) {
    //     ListNode prev = null;
    //     ListNode curr = head;

    //     while (curr != null) {
    //         ListNode temp = curr.next;
    //         curr.next = prev;
    //         prev = curr;
    //         curr = temp;
    //     }
    //     return prev;
    // }
    public int getDecimalValue(ListNode head) {
        // head = reverse (head);
        ListNode temp = head;
        int decimal = 0;
        int power = 0;
        while (temp != null) {
            decimal += temp.val * Math.pow(2, power);
            power++;
            temp = temp.next;
        }
        return decimal;
    }
}