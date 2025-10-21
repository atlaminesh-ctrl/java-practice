import java.util.Scanner;

class Test_10{
	public static void main(String args[]){
		Scanner scn = new Scanner(System.in);
		System.out.println("please enter the number :  ");
		int userInput = scn.nextInt(); 
		int result=rec(userInput);
		
		System.out.println("The fractional numbers are  : "+result);
}
private static int rec(int n){
	if(n<=1){
		return 1;	
	}
	int x = n*rec(n-1);
	System.out.println("print the values Minnnu " + n + " : " + x);
	return x;
 }
}