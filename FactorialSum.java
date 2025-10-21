import java.util.Scanner;
class FactorialSum{
	public static void main(String[] args){
		int fact=1;
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number : ");
		int res=sc.nextInt();
		for(int i=1;i<=res;i++){
			fact=fact*i;
		}
		System.out.println("the answer is : "+fact);
    }
}