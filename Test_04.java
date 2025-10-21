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

class Test_04{
public static void main(String[] args){
  
  Student e1=new Student();
  Student e2=new Student();
 // Example e3=new Example();
  e1.setSNO(1);
  e1.setSNAME("mk");
  e2.setSNO(2);
  e2.setSNAME("km");
 
 e1.display();
 e2.display();
 
  System.out.println(e1.getSNO()+"  "+e1.getSNAME());
  System.out.println(e2.getSNO()+"  "+e2.getSNAME());
 }
}