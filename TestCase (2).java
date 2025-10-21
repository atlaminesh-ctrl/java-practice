class Example{
 static int a=12;
        int x=20;
}
class TestCase{
   public static void main(String args[]){
   
    Example e1=new Example();
    Example e2=new Example();
       
    System.out.println(e1.a +"  "+ e1.a);
    System.out.println(e2.x +"  "+ e2.x);
      
    e1.a=13;
	e2.x=14;
   
     System.out.println(e1.a +"  "+ e1.a);
	 System.out.println(e2.x +"  "+ e2.x);

  }
   
}