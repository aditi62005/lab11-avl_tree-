public class AVLTreeDriver {
    public static void main(String[] args) {
        AVLTree t = new AVLTree();

        t.insert(10);
        t.insert(20);
        t.insert(30);
        t.insert(5);
        t.insert(4);
        t.insert(8);
        t.insert(25);

        System.out.print("Inorder: ");
        t.inorder();

        System.out.print("Preorder: ");
        t.preorder();

        System.out.print("Postorder: ");
        t.postorder();
    }
}
