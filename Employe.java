class Employe{
String employeName;
int    employeId;
long   employeContactNum;
 
 public Employe(String ename,int eid,long econtactNum){
       employeName = ename;
	   employeId = eid;
	   employeContactNum = econtactNum;
}
public static void main(String[] args){
Employe e1 = new Employe("santosh",1234,9502644116L);
Employe e2= new Employe("abhi",12345,6281485059L);
//Employe e3 = new employe();
System.out.println(e1.employeName +"....."+  e1.employeId +"....."+ e1.employeContactNum +"....." );
System.out.println(e2.employeName +"....."+  e2.employeId +"....."+ e2.employeContactNum +"....." );                                                               
}
}