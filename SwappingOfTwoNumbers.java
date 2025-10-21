class SwappingOfTwoNumbers{
public static void main(String[] args){
  int a= 70;
  int b= 110;
  System.out.println("Before swapping : a= "  + a +" b= " +b);
  a=a+b;//70+110=180
  b=a-b;//180-110=70
  a=a-b;//180-70=110
  System.out.println("After swapping : a= "  + a +" b= " +b);
  }
}