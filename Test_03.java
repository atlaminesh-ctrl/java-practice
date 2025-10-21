class Student{
 int sno;
 String sname;
 
 void setSNO(int sno){
 this.sno = sno;
 }
 
 void setSNAME(String sname){
 this.sname = sname;
 }
  
 void display(){
 System.out.println(sno);
 System.out.println(sname); 
 }
 
 int getSNO(){
 return sno;   
	}
   
 String getSNAME(){
 return sname;
 }
 
 //void display(){
 //System.out.println(x); 
 //System.out.println(y); 
 //}
}

class Test_03{
public static void main(String[] args){
  
  Example e1=new Example();
  Example e2=new Example();
 // Example e3=new Example();
  e1.setsno(1);
  e1.setsname(mk);
  e2.setsno(2);
  e2.setsname(km);
 
 e1.display();
 e2.display();
 
  System.out.println(e1.getsno()+"  "+e1.getsname());
  System.out.println(e2.getsno()+"  "+e2.getsname());
 }
}