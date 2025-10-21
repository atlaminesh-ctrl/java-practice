import java.util.Scanner;
class Rum{
public static void main(String[] args){
int x =104;
Scanner scn=new Scanner(System.in);
int y=scn.nextInt();

try{
int q=x/y;
//System.out.println("print q = "+q);
}catch(ArithmeticException ae){
	System.out.println("we will handle this scnerio seperatly");
}
System.out.println("print q = "+q);

  } 
}