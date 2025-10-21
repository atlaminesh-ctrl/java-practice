class Example{
	int a;
	String b;
	
{
System.out.println("HLO Minesh");
}

Example(){
System.out.println();
}
Example(String s){
	System.out.println(b);
	this.b=s;	
System.out.println(s);

}

Example(int x){
System.out.println(a);
a=x;
System.out.println(a);
}
}

class Test_06{
public static void main(String args[]){

Example i1=new Example();
Example i2=new Example("santosh");
Example i3=new Example(10);

}
}