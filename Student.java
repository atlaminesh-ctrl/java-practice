class Student{
	int a= 10;
    String s="minesh";
    float f1=1.0f;
public static void main(String[] args){
	Student s1=new Student();	
System.out.println(s1.a);
System.out.println(s1.s);
System.out.println(s1.f1);
s1.m1();
}
 int m1(){
	Student  s2=new Student();
System.out.println("i love music");
s2.m1();
return;
}
}