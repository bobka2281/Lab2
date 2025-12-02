import java.util.*;

public class AVLTree extends BSTTree {

    private class AVLNode extends Node {
        int height;

        public AVLNode(int val) {
            super(val);
            this.height = 1;
        }
    }

    private int height(Node n) {
        return n == null ? 0 : ((AVLNode) n).height;
    }

    private int getBal(Node n) {
        return n == null ? 0 : height(n.left) - height(n.right);
    }

    private void updH(Node n) {
        ((AVLNode) n).height = 1 + Math.max(height(n.left), height(n.right));
    }


    private Node rR(Node y) {
        Node x = y.left;
        Node z = x.right;

        x.right = y;
        y.left = z;

        updH(y);
        updH(x);
        return x;
    }

    private Node rL(Node x) {
        Node y = x.right;
        Node z = y.left;

        y.left = x;
        x.right = z;

        updH(x);
        updH(y);
        return y;
    }

    private Node balance(Node node) {
        updH(node);
        int bl = getBal(node);

        if (bl > 1) {
            if (getBal(node.left) < 0) node.left = rL(node.left);
            return rR(node);
        }
        if (bl < -1) {
            if (getBal(node.right) > 0) node.right = rR(node.right);
            return rL(node);
        }
        return node;
    }


    public Node insertAVL(Node node, int val) {
        if (node == null) return new AVLNode(val);
        if (val < node.val) node.left = insertAVL(node.left, val);
        else if (val > node.val) node.right = insertAVL(node.right, val);
        else return node;

        return balance(node);
    }
    @Override
    public void insert(int val) {
        root = insertAVL(root, val);
    }

    public Node deleteAVL(Node node, int val) {
        if (node == null) return null;

        if (val < node.val) node.left = deleteAVL(node.left, val);
        else if (val > node.val) node.right = deleteAVL(node.right, val);
        else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            Node minNode = node.right;
            while (minNode.left != null) minNode = minNode.left;

            node.val = minNode.val;
            node.right = deleteAVL(node.right, minNode.val);
        }

        return balance(node);
    }
    @Override
    public void delete(int val) {
        root = deleteAVL(root, val);
    }
    public void main(String[] args) {
        int[] sizes = {100, 500, 1000, 5000, 10000, 25000, 50000, 100000, 200000};

        System.out.println("n\th");

        Random rand = new Random();

        for (int n : sizes) {
            AVLTree tree = new AVLTree();

            Set<Integer> uniqueKeys = new HashSet<>();
            while (uniqueKeys.size() < n) {
                uniqueKeys.add(rand.nextInt(n * 10));
            }
            List<Integer> shuffledKeys = new ArrayList<>(uniqueKeys);
            Collections.shuffle(shuffledKeys);

            for (int val : shuffledKeys) {
                tree.insert(val);
            }

            int h = tree.getHeight();
            System.out.println(n + "\t\t" + h);
        }
        for (int n : sizes) {
            AVLTree tree = new AVLTree();

            for (int i = 0; i < n; i++) {
                tree.insert(i);
            }

            System.out.println(n + "\t\t" + tree.getHeight());
        }
    }
}