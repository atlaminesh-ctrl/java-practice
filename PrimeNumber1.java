import java.util.Scanner;
class PrimeNumber1{
public static void main(String args[]){
	
	Scanner scn = new Scanner(System.in);
	System.out.print("Enter the number : ");
	int input_value=scn.nextInt();
	
	boolean prime=true;
	int num =2;
		while(num<=input_value/2){
			if(num%2==0){
				prime = false;
				break;
			}
			System.out.print(num + " ");
			num++;
			
		}
	if(prime){
		System.out.println(input_value + "It is a prime number");
	}else {
		System.out.println(input_value + "It is not prime number");
	}
  }
}