class Main {
    public static void main(String[] args) {
        AVLtree tree = new AVLtree();
        int[] nums = {10, 20, 30, 40, 50, 25};

        for (int n : nums) {
            tree.insert(n);
        }

        System.out.println("Preorder traversal:");
        tree.preorder();

        System.out.println("Inorder traversal:");
        tree.inorder();

        System.out.println("Postorder traversal:");
        tree.postorder();

        System.out.println("\nTree height: " + tree.height());
        System.out.println("Is balanced? " + tree.balanced());
    }
}
