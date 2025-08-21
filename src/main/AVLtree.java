// This is a self balancing binary search tree which is a binary search tree with the difference of the height of the left and right subtree is less than or equal to 1
//Algo
/**-
1,insert normally n
2, Start from node n and find the first unbalanced node
3,ding one of the 4 rules to rotate the tree to make it balanced
4,Left , Left cases and the Left , Right cases
Right, Right cases and the Right, Left cases 
-**/
import java.util.*;

class AVLtree {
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

  public AVLtree() {

  }

  // yet to be defined
  public int height(node node) {
    if (node == null) {
      return -1;
    } else {
      return node.height;
    }
  }
  public int height() {
      return height(root);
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
    return Rotate(node);
  }
  //Rotate Function ----->
  public node Rotate(node node) {
      int balance = height(node.left) - height(node.right);

      // Left heavy
      if (balance > 1) {
          if (height(node.left.left) >= height(node.left.right)) {
              // Left Left case
              return rightrotate(node);
          } else {
              // Left Right case
              node.left = leftrotate(node.left);
              return rightrotate(node);
          }
      }

      // Right heavy
      if (balance < -1) {
          if (height(node.right.right) >= height(node.right.left)) {
              // Right Right case
              return leftrotate(node);
          } else {
              // Right Left case
              node.right = rightrotate(node.right);
              return leftrotate(node);
          }
      }

      return node;
  }


  public node rightrotate(node p) {
    node c = p.left;
    node t = c.right;   

    c.right = p;
    p.left = t;

    // Update heights
    p.height = Math.max(height(p.left), height(p.right)) + 1;
    c.height = Math.max(height(c.left), height(c.right)) + 1;

    return c;
  }

  public node leftrotate(node c) {
    node p = c.right;
    node t = p.left;   

    p.left = c;
    c.right = t;

    // Update heights
    c.height = Math.max(height(c.left), height(c.right)) + 1;
    p.height = Math.max(height(p.left), height(p.right)) + 1;

    return p;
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
  //PREORDER
  public void preorder(){
    preorder(root);
  }
  public void preorder(node node) {
    if (node == null) {
      return;
    }
    System.out.println(node.value+" ");
    preorder(node.left);
    preorder(node.right);
  }
  // INORDER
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
  //POSTORDER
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
