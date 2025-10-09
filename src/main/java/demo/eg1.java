package demo;

import javax.swing.text.AbstractDocument;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.*;

public class eg1 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

//        head = [1,9,9,9,9,9,9,9,9,9]
//        ListNode head = new ListNode(1);
//        head.next = new ListNode(2);
//        head.next.next = new ListNode(3);
//        head.next.next.next = new ListNode(4);
//        head.next.next.next.next = new ListNode(5);
//        head.next.next.next.next.next = new ListNode(9);
//        head.next.next.next.next.next.next = new ListNode(9);
//        head.next.next.next.next.next.next.next = new ListNode(9);
//        head.next.next.next.next.next.next.next.next = new ListNode(9);
//        head.next.next.next.next.next.next.next.next.next = new ListNode(9);


        Node head = new Node(1);
        head.random = null;
        head.next = new Node(2);
        head.next.random = head;

        if (head == null) {
            return;
        }

        Node newHead = new Node(head.val);

        Node pHead = head;
        Node pNewHead = newHead;

        Map<Node, Node> map = new HashMap<>();

        map.put(head, newHead);

        while (pHead.next != null) {
            pNewHead.next = new Node(pHead.next.val);
            pNewHead = pNewHead.next;
            pHead = pHead.next;
            map.put(pHead, pNewHead);
        }

        pHead = head;
        pNewHead = newHead;

        while (pHead != null) {
            pNewHead.random = map.get(pHead.random);
            pHead = pHead.next;
            pNewHead = pNewHead.next;
        }

        System.out.println(0);












    }
}
