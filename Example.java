class Example{
static void m1(){
System.out.println("m1");
}
 void m2(){
 System.out.println("m2");
}
public static void main(String[] args){
System.out.println("m1");
m1();
Example e1=new Example();
e1.m2();
System.out.println("m2");
 }
}