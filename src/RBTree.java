import java.util.*;

public class RBTree extends BSTTree {

    private class RBNode extends Node {
        String color;
        RBNode parent;

        public RBNode(int val) {
            super(val);
            this.color = "red";
            this.parent = null;
        }
    }

    private void rL(Node p) {
        RBNode parent = (RBNode) p;
        RBNode child = (RBNode) parent.right;

        parent.right = child.left;
        if (child.left != null) ((RBNode) child.left).parent = parent;

        child.parent = parent.parent;
        if (parent.parent == null) root = child;
        else if (parent == parent.parent.left) parent.parent.left = child;
        else parent.parent.right = child;
        child.left = parent;
        parent.parent = child;
    }

    private void rR(Node p) {
        RBNode parent = (RBNode) p;
        RBNode child = (RBNode) parent.left;

        parent.left = child.right;
        if (child.right != null) ((RBNode) child.right).parent = parent;

        child.parent = parent.parent;
        if (parent.parent == null) root = child;
        else if (parent == parent.parent.right) parent.parent.right = child;
        else parent.parent.left = child;

        child.right = parent;
        parent.parent = child;
    }


    @Override
    public void insert(int val) {
        RBNode node = new RBNode(val);
        if (root == null) {
            node.color = "black";
            root = node;
            return;
        }

        Node curr = root;
        Node parent = null;
        while (true) {
            parent = curr;
            if (val < curr.val) {
                curr = curr.left;
                if (curr == null) {
                    parent.left = node;
                    node.parent = (RBNode) parent;
                    break;
                }
            } else if (val > curr.val) {
                curr = curr.right;
                if (curr == null) {
                    parent.right = node;
                    node.parent = (RBNode) parent;
                    break;
                }
            } else return;
        }

        while (node != root && ((RBNode) node.parent).color.equals("red")) {
            RBNode father = node.parent;
            RBNode grandFather = father.parent;
            if (father == grandFather.left) {
                RBNode uncle = (RBNode) grandFather.right;

                if (uncle != null && uncle.color.equals("red")) {
                    father.color = "black";
                    uncle.color = "black";
                    grandFather.color = "red";
                    node = grandFather;
                } else {
                    if (node == father.right) {
                        node = father;
                        rL(node);
                        father = node.parent;
                        grandFather = father.parent;
                    }
                    father.color = "black";
                    grandFather.color = "red";
                    rR(grandFather);
                }
            }
            else {
                RBNode uncle = (RBNode) grandFather.left;

                if (uncle != null && uncle.color.equals("red")) {
                    father.color = "black";
                    uncle.color = "black";
                    grandFather.color = "red";
                    node = grandFather;
                } else {
                    if (node == father.left) {
                        node = father;
                        rR(node);
                        father = node.parent;
                        grandFather = father.parent;
                    }
                    father.color = "black";
                    grandFather.color = "red";
                    rL(grandFather);
                }
            }
        }
        ((RBNode) root).color = "black";
    }

    @Override
    public void delete(int val) {
        RBNode node = (RBNode) root;
        while (node != null && node.val != val) {
            if (val < node.val) node = (RBNode) node.left;
            else node = (RBNode) node.right;
        }
        if (node == null) return;

        if (node.left != null && node.right != null) {
            RBNode s = (RBNode) node.right;
            while (s.left != null) s = (RBNode) s.left;
            node.val = s.val;
            node = s;
        }

        RBNode replacement = (node.left != null) ? (RBNode) node.left : (RBNode) node.right;

        if (replacement != null) {
            replacement.parent = node.parent;
            if (node.parent == null) root = replacement;
            else if (node == node.parent.left) node.parent.left = replacement;
            else node.parent.right = replacement;

            if (node.color.equals("black")) {
                fixDelete(replacement);
            }
        } else if (node.parent == null) {
            root = null;
        } else {
            if (node.color.equals("black")) {
                fixDelete(node);
            }
            if (node.parent != null) {
                if (node == node.parent.left) node.parent.left = null;
                else node.parent.right = null;
                node.parent = null;
            }
        }
    }

    private void fixDelete(RBNode x) {
        while (x != root && (x.color.equals("black"))) {
            if (x == x.parent.left) {
                RBNode sib = (RBNode) x.parent.right;

                //  Брат красный
                if (sib.color.equals("red")) {
                    sib.color = "black";
                    x.parent.color = "red";
                    rL(x.parent);
                    sib = (RBNode) x.parent.right;
                }

                //  Дети брата черные
                if ((sib.left == null || ((RBNode) sib.left).color.equals("black")) &&
                        (sib.right == null || ((RBNode) sib.right).color.equals("black"))) {
                    sib.color = "red";
                    x = x.parent;
                } else {
                    //  Ближний племянник красный (Зигзаг)
                    if (sib.right == null || ((RBNode) sib.right).color.equals("black")) {
                        ((RBNode) sib.left).color = "black";
                        sib.color = "red";
                        rR(sib);
                        sib = (RBNode) x.parent.right;
                    }
                    // Дальний племянник красный
                    sib.color = x.parent.color;
                    x.parent.color = "black";
                    ((RBNode) sib.right).color = "black";
                    rL(x.parent);
                    x = (RBNode) root;
                }
            } else {
                // Симметрично для правой стороны
                RBNode sib = (RBNode) x.parent.left;

                if (sib.color.equals("red")) {
                    sib.color = "black";
                    x.parent.color = "red";
                    rR(x.parent);
                    sib = (RBNode) x.parent.left;
                }

                if ((sib.right == null || ((RBNode) sib.right).color.equals("black")) &&
                        (sib.left == null || ((RBNode) sib.left).color.equals("black"))) {
                    sib.color = "red";
                    x = x.parent;
                } else {
                    if (sib.left == null || ((RBNode) sib.left).color.equals("black")) {
                        ((RBNode) sib.right).color = "black";
                        sib.color = "red";
                        rL(sib);
                        sib = (RBNode) x.parent.left;
                    }
                    sib.color = x.parent.color;
                    x.parent.color = "black";
                    ((RBNode) sib.left).color = "black";
                    rR(x.parent);
                    x = (RBNode) root;
                }
            }
        }
        x.color = "black";
    }

    public void main(String[] args) {
        int[] sizes = {100, 500, 1000, 5000, 10000, 25000, 50000, 100000, 200000};

        System.out.println("n\th");

        Random rand = new Random();

        for (int n : sizes) {
            RBTree tree = new RBTree();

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
            RBTree tree = new RBTree();

            for (int i = 0; i < n; i++) {
                tree.insert(i);
            }

            System.out.println(n + "\t\t" + tree.getHeight());
        }
    }
}