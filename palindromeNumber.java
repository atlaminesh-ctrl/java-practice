import java.util.Scanner;
class palindromeNumber {
public static void main(String args[]){
	Scanner scn=new Scanner(System.in);
	System.out.print("Enter the value : ");
	int value = scn.nextInt();
	
	int original = value;
	int reverse=0; 
	scn.close();
	while (value>0){
		int remainder=value%10;
		reverse= reverse*10+remainder;
		value = value/10;
	}
	System.out.println("reversed number : "+reverse);
	if(original == reverse){
		System.out.println(" Yes it is ");
	}	
	
  }

}