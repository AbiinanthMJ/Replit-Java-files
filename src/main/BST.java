import java.util.*;
class Main{
   private int value;
  private Main left;
  private Main right;
  //constructor
  public Main(int value){
    this.value = value;
  }
  //getter function
  public int getvalue(){
    return value ;
  }
  public static void main(String[] args){
    System.out.print("this is from main function ");
  }
}
