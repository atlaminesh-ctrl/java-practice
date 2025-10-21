class ReversingNumber{
public static void main(String args[]){
	int input_value=234;
	int reverse=0;
		while(input_value>0){
		 int reminder=input_value%10;
		   	 reverse=reverse*10+reminder;
			 input_value=input_value/10;
		}
		System.out.println(reverse);
}}