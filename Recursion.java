public class Recursion {
	public static void main(String[] args){
		int output = fact(4);
		System.out.println("print the values : " + output);
	}
	public static int fact(int a){
		if(a<1){
			return 1;	
		}
		int x = a * fact(a-1);
		System.out.println("print the values Minnnu " + a + " : " + x);
		return x;
    }

}