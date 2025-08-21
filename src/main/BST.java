import java.util.*;

class BST {
  class node {
    private int value;
    private node left;
    private node right;
    private int height;

    // constructor
    public node(int value) {
      this.value = value;
    }

    // getter function
    public int getvalue() {
      return value;
    }
  }

  private node root;

  public BST() {

  }

  // yet to be defined
  public int height(node node) {
    if (node == null) {
      return -1;
    } else {
      return node.height;
    }
  }

  // while the root node is empty;
  public boolean isEmpty() {
    return root == null;
  }

  public void insert(int value) {
    root = insert(root, value);
  }

  // inserting the value in the tree
  public node insert(node node, int value) {
    if (node == null) {// this is because we need to create a new node when ever the node becomes null;
      node = new node(value);
      return node;
    }
    if (value < node.value) {// until the value is less than the node value we need to go to the left of the
                             // tree
      node.left = insert(node.left, value);
    }
    if (value > node.value) {
      node.right = insert(node.right, value);
    }
    node.height = Math.max(height(node.left), height(node.right)) + 1;// how is height calculated ??? --The maximum of
                                                                      // the right hand side and the left hand side
    return node;
  }

  public boolean balanced() {
    return balanced(root);
  }

  public boolean balanced(node node) {
    if (node == null) {
      return true;
    }
    return Math.abs(height(node.left) - height(node.right)) <= 1 && balanced(node.left) && balanced(node.right);
  }

  public void display() {
    display(root, "");
  }

  public void display(node node, String indent) {//--> Normal method to display the tree prints the left first and then the right when it backtracks
    if (node == null) {
      return;
    }
    System.out.println(indent + node.value);
    display(node.left, indent + "\t");
    display(node.right, indent + "\t");
  }

  public void populatesortedarray(int[] arr) {
    populatesortedarray(arr, 0, arr.length);
  }

  public void populatesortedarray(int[] arr, int start, int end) {
    if (start >= end) {
      return;
    }
    int mid = (start + end) / 2;
    insert(arr[mid]);
    populatesortedarray(arr, start, mid);
    populatesortedarray(arr, mid + 1, end);
  }
  public void inorder() {
    inorder(root); 
  }
  private void inorder(node node) {//top to down -->L N R
    if (node == null) {
        return;
    }
    inorder(node.left);             
    System.out.println(node.value + " ");   
    inorder(node.right);           
  }
  public void postorder() {
    postorder(root); 
  }
  private void postorder(node node) {//--->L R N
    if (node == null) {
        return;
    }
    postorder(node.left);                
    postorder(node.right); 
    System.out.println(node.value + " ");
  }
  
}
