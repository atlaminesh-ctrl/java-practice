class eample {
int a=10;
int b=20;
}
class Variables{
 public static void main(String args[]){
	int a=23;
	int b=m();
	int c=a+b;
	 String d="Mk";
	 String d1=p();
	 double d2=45.987;
	 double d3=Double.parseDouble(p()); 
	System.out.println("a: " + a);
	System.out.println("b: " + b);
	System.out.println("c:   " +c);
	System.out.println("d:   " + d);
	System.out.println("d1:  " + d1);
	System.out.println("d2:  " + d2);
	System.out.println("d3:  " + d3);
	 }
	 static int m(){
	 return 40;
	  }
	 static String p(){
	 return "123";
	  }
	 static double k(){
	 return 89.09;
	  }
}