import java.util.*;

class Node {
    int value;
    Node next;

    Node(int value, Node node) {
        this.value = value;
        this.next = node;
    }
}

public class LLProblems {

    public static void main(String args[]) {
        // Node six = new Node(6, null);
        Node five = new Node(5, null);
        Node four = new Node(4, five);
        Node three = new Node(3, four);
        Node two = new Node(2, three);
        Node head = new Node(1, two);

        // oddEvenPositions(head);
        evenOddPositions(head);
        // reverseALinkedList(head);
        // detectAndRemoveLoop();

    }

    private static void detectAndRemoveLoop() {

        Node five = new Node(5, null);
        Node four = new Node(4, five);
        Node three = new Node(3, four);
        Node two = new Node(2, three);
        Node head = new Node(1, two);
        five.next = three;

        Node slow = head, fast = head;

        while (slow != null && fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) { // there is a loop
                removeLoop(head, slow);
                while (head != null) {
                    System.out.print(head.value + " ");
                    head = head.next;
                }
                return;
            }
        }
        System.out.println("loop not present");

    }

    private static void removeLoop(Node head, Node loop) {
        Node p1 = loop, p2 = loop;
        p2 = p2.next;
        int count = 1;

        while (p1 != p2) {
            ++count;
            p2 = p2.next;
        }
        System.out.println("loop count: " + count);
        p2 = head;
        p1 = head;
        while (count-- > 0) {
            p2 = p2.next;
        }

        Node prev = null;
        while (p1 != p2) {
            p1 = p1.next;
            prev = p2;
            p2 = p2.next;
        }
        prev.next = null;

       

    }

    private static void reverseALinkedList(Node head) {
        Node cur = head, prev = null, next = null;
        while (cur != null) {
            next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }

        while (prev != null) {
            System.out.print(prev.value + "  ");
            prev = prev.next;
        }
    }

    private static void oddEvenPositions(Node head) {
        // 1->2->3->4->5 to // 1->3->5->2->4

        Node odd = head;
        Node evenHead = head.next;
        Node even = evenHead;

        while (odd != null && even != null && odd.next != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;
            even = even.next;
        }

        odd.next = evenHead;

        while (head != null) {
            System.out.println(head.value + "  ");
            head = head.next;
        }

    }

    private static void evenOddPositions(Node head) {
        // 1->2->3->4->5 to // 1->3->5->2->4

        Node odd = head;
        Node even = head.next;
        Node evenHead = even;
        Node oddHead = odd;
        Node prev = null;

        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;

            // prev = even;
            if (even.next != null)
                even = even.next;
        }

        odd.next = null;

        // if(even != null)
        even.next = oddHead;
        // else
        // prev.next = oddHead;

        while (evenHead != null) {
            System.out.println(evenHead.value + "  ");
            evenHead = evenHead.next;
        }

    }
}