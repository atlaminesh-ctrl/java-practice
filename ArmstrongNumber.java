
import java.util.Scanner;
class ArmstrongNumber{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number : ");
		int input_val=sc.nextInt();
		int sum=0;
		int x = input_val;
		
		while(input_val>0){
			int mod_val = input_val%10;
			sum += (mod_val * mod_val * mod_val);
			
			input_val = input_val/10;
		}
		if(x==sum){
			System.out.print("it is an armstrong number ");
		}else{
			System.out.print("it is not a armstron number ");
		}
	}
}
