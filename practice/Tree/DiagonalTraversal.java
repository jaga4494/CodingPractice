package Tree;

import java.util.*;

class ListNode {
    int val;
    ListNode left, right;

    ListNode(int val) {
        this.val = val;
        left = right = null;
    }
}

public class DiagonalTraversal {
    ListNode root;

    public DiagonalTraversal() {
    }

    public DiagonalTraversal(ListNode node) {
        root = node;
    }

    private void diagonalPrint() {
        Map<Integer, ArrayList<Integer>> map = new TreeMap<>();
        ListNode node = root;

        helper(node, 0, map);
        for(ArrayList<Integer> list: map.values()) {
            System.out.println(list);
        }
    }

    private void helper(ListNode root, int hd, Map<Integer, ArrayList<Integer>> map) {
        if(root == null) return;

        ArrayList<Integer> list = new ArrayList<>();
        if(map.containsKey(hd)) {
            list = map.get(hd);
        }
        list.add(root.val);
        map.put(hd, list);

        helper(root.left, hd + 1, map);
        helper(root.right, hd, map);
        
    }

    public static void main(String[] args) {

        ListNode root = new ListNode(8);
        root.left = new ListNode(3);
        root.right = new ListNode(10);
        root.left.left = new ListNode(1);
        root.left.right = new ListNode(6);
        root.right.right = new ListNode(14);
        root.right.right.left = new ListNode(13);
        root.left.right.left = new ListNode(4);
        root.left.right.right = new ListNode(7);

        DiagonalTraversal diagonalTraversal = new DiagonalTraversal(root);
        diagonalTraversal.diagonalPrint();

    }

}
