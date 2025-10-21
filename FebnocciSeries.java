class FebnocciSeries{
	public static void main(String args[]){
	int a=0;
	int b=1;
	int c=a+b;
		for(int i=1;i<=10;i++){
		System.out.println(a);
		c=a+b;
		a=b;
		b=c;
		System.out.println( );
		}
	}
}