class AVLNode {
    int key, height;
    AVLNode left, right;

    AVLNode(int k) {
        key = k;
        height = 1;
        left = null;
        right = null;
    }
}

public class AVLTree {

    AVLNode root;

    int height(AVLNode n) {
        if (n == null) return 0;
        return n.height;
    }

    int max(int a, int b) {
        return (a > b) ? a : b;
    }

    int getBalance(AVLNode n) {
        if (n == null) return 0;
        return height(n.left) - height(n.right);
    }

    AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;

        return x;
    }

    AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;

        return y;
    }

    AVLNode leftRightRotate(AVLNode z) {
        z.left = leftRotate(z.left);
        return rightRotate(z);
    }

    AVLNode rightLeftRotate(AVLNode y) {
        y.right = rightRotate(y.right);
        return leftRotate(y);
    }

    public void insert(int k) {
        root = insert(root, k);
    }

    private AVLNode insert(AVLNode n, int k) {
        if (n == null) return new AVLNode(k);

        if (k < n.key)
            n.left = insert(n.left, k);
        else if (k > n.key)
            n.right = insert(n.right, k);
        else
            return n;

        n.height = 1 + max(height(n.left), height(n.right));
        int b = getBalance(n);

        if (b > 1 && k < n.left.key) return rightRotate(n);
        if (b < -1 && k > n.right.key) return leftRotate(n);
        if (b > 1 && k > n.left.key) return leftRightRotate(n);
        if (b < -1 && k < n.right.key) return rightLeftRotate(n);

        return n;
    }

    public void inorder() {
        inorder(root);
        System.out.println();
    }

    private void inorder(AVLNode n) {
        if (n != null) {
            inorder(n.left);
            System.out.print(n.key + " ");
            inorder(n.right);
        }
    }

    public void preorder() {
        preorder(root);
        System.out.println();
    }

    private void preorder(AVLNode n) {
        if (n != null) {
            System.out.print(n.key + " ");
            preorder(n.left);
            preorder(n.right);
        }
    }

    public void postorder() {
        postorder(root);
        System.out.println();
    }

    private void postorder(AVLNode n) {
        if (n != null) {
            postorder(n.left);
            postorder(n.right);
            System.out.print(n.key + " ");
        }
    }
}
