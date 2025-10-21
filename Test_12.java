import java.util.Scanner;
class Test_12{
	public static void main(String args[]){
		Scanner scn = new Scanner(System.in);
		System.out.println("Eneter the value : ");
		int userInput = scn.nextInt();
		int result = rec(userInput);
	}
	private static int rec(int a){
	if(a <1){
		return 1;
	}
    int output = a*(a+1)/2;
    System.out.println("The numbers are : "+ a +" : "+output);
return output;	
	}
} 