package Tree;

import java.util.*;

class ListNode {
    int val;
    ListNode left, right;
    int hd;

    ListNode(int val) {
        this.val = val;
        left = right = null;
        hd = Integer.MAX_VALUE;
    }
}

class TreeView {
    ListNode root;

    public TreeView() {
    }

    public TreeView(ListNode node) {
        root = node;
    }

    public void bottomView() {
        if (root == null)
            return;

        int hd = 0;

        Map<Integer, Integer> map = new TreeMap<>();
        Queue<ListNode> q = new LinkedList<>();

        root.hd = 0;
        q.add(root);

        while (!q.isEmpty()) {
            ListNode temp = q.poll();

            hd = temp.hd;
            map.put(hd, temp.val);

            if (temp.left != null) {
                temp.left.hd = hd - 1;
                q.add(temp.left);
            }

            if (temp.right != null) {
                temp.right.hd = hd + 1;
                q.add(temp.right);
            }
        }

        for (Integer val : map.values()) {
            System.out.println(val + " ");
        }

    }

    public void verticalOrder() {
        if (root == null)
            return;

        int hd = 0;

        Map<Integer, ArrayList<Integer>> map = new TreeMap<>();
        Queue<ListNode> q = new LinkedList<>();

        root.hd = 0;
        q.add(root);

        while (!q.isEmpty()) {
            ListNode temp = q.poll();

            hd = temp.hd;

            if (map.containsKey(hd)) {
                map.get(hd).add(temp.val);
            } else {
                ArrayList<Integer> list = new ArrayList<>();
                list.add(temp.val);
                map.put(hd, list);
            }

            if (temp.left != null) {
                temp.left.hd = hd - 1;
                q.add(temp.left);
            }

            if (temp.right != null) {
                temp.right.hd = hd + 1;
                q.add(temp.right);
            }
        }

        for (ArrayList<Integer> list : map.values()) {
            for (Integer i : list) {
                System.out.print(i + " ");
            }
            System.out.println();
        }

    }

    public static void main(String args[]) {
        // bottomViewMain();
        // verticalOrderMain();
        // printRootToNode();
        // printAllRootToLeafPaths();
        maxSumPathBetween2Leaves();

    }

    private static void maxSumPathBetween2Leaves() {
        ListNode tree = new ListNode(-15);
        tree.left = new ListNode(5);
        tree.right = new ListNode(6);
        tree.left.left = new ListNode(-8);
        tree.left.right = new ListNode(1);
        tree.left.left.left = new ListNode(2);
        tree.left.left.right = new ListNode(6);
        tree.right.left = new ListNode(3);
        tree.right.right = new ListNode(9);
        tree.right.right.right = new ListNode(0);
        tree.right.right.right.left = new ListNode(4);
        tree.right.right.right.right = new ListNode(-1);
        tree.right.right.right.right.left = new ListNode(10);

        Integer maxSum = Integer.MIN_VALUE;
        System.out.println("max leaf to leaf sum is " + maxSumPathBetween2LeavesHelper(tree,maxSum));

    }

    // not working
    private static int maxSumPathBetween2LeavesHelper(ListNode root, Integer maxSum) {
        if(root == null) return 0;

        if(root.left == null && root.right == null) return root.val;

        int l = maxSumPathBetween2LeavesHelper(root.left, maxSum);
        int r = maxSumPathBetween2LeavesHelper(root.right, maxSum);

        maxSum = Math.max(maxSum, l + r + root.val);
        return Math.max(l, r) + root.val;

    }

    private static void printAllRootToLeafPaths() {
        ListNode root=new ListNode(1);
        root.left = new ListNode(2);
        root.right = new ListNode(3);
        root.left.left = new ListNode(4);
        root.left.right = new ListNode(5);
        root.right.left = new ListNode(6);
        root.right.right = new ListNode(7);
     
        List<String> path = new ArrayList<>();
        // getAllRootToLeafPaths1(root, path, new StringBuilder());
        getAllRootToLeafPaths2(root, path, "");
        System.out.println(path);
    }

    private static void getAllRootToLeafPaths1(ListNode root, List<String> path, StringBuilder sb) {

        if(root == null) {
            path.add(sb.toString());
            return;
        }

        int len = sb.length();
        sb.append(root.val);
        
        if(root.left == null && root.right == null) {
            path.add(sb.toString());
        } else {
            sb.append("->");
            getAllRootToLeafPaths1(root.left, path, sb);
            getAllRootToLeafPaths1(root.right, path, sb);
        }
        sb.setLength(len);
    }

    private static void getAllRootToLeafPaths2(ListNode root, List<String> path, String s) {

        if(root == null) {
            path.add(s);
            return;
        }

        if(root.left == null && root.right == null) {
            path.add(s + root.val);
        } else {
            getAllRootToLeafPaths2(root.left, path, s + root.val + "->");
            getAllRootToLeafPaths2(root.right, path, s + root.val + "->");
        }
    }

    private static void printRootToNode() {
        ListNode root=new ListNode(1);
        root.left = new ListNode(2);
        root.right = new ListNode(3);
        root.left.left = new ListNode(4);
        root.left.right = new ListNode(5);
        root.right.left = new ListNode(6);
        root.right.right = new ListNode(7);
     
        List<Integer> path = new ArrayList<>();
        if(hasPath(root, 5, path)) {
            System.out.println(path);
            
        } else {
            System.out.println("no path");
        }
    }

    private static boolean hasPath(ListNode root, int x, List<Integer> path) {
        if(root == null) return false;

        path.add(root.val);
        if(root.val == x) return true;

        if(hasPath(root.left, x, path) || hasPath(root.right, x, path)) {
            return true;
        }
        path.remove(path.size()-1);
        return false;

    }

    private static void verticalOrderMain() {
        ListNode node = new ListNode(1);
        node.left = new ListNode(2);
        node.right = new ListNode(3);
        node.right.left = new ListNode(6);
        node.right.right = new ListNode(7);
        node.left.left = new ListNode(4);
        node.left.right = new ListNode(5);
        node.right.right.left = new ListNode(8);
        node.right.right.right = new ListNode(9);

        TreeView root = new TreeView(node);
        root.verticalOrder();
    }

    private static void bottomViewMain() {
        ListNode node = new ListNode(20);
        node.left = new ListNode(8);
        node.right = new ListNode(22);
        node.right.left = new ListNode(4);
        node.right.right = new ListNode(25);
        node.left.left = new ListNode(5);
        node.left.right = new ListNode(3);
        node.left.right.left = new ListNode(10);
        node.left.right.right = new ListNode(14);

        TreeView root = new TreeView(node);
        root.bottomView();
    }
}