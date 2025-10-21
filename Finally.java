class Finally {
    public static void main(String[] args) {
        try {
            int i = 10 / 0;
			int c=i;
        } catch (ArithmeticException ae) {
            System.out.println("  ");
			System.out.println(11 / 11);
		}
        finally {
            int s = 12 / 6;
            System.out.println(12 / 6);
        }
    
            System.out.println(11);
        }
    }


class Finally{
	public static void main(String args[]){
		try{
		System.out.println("It must be printed by the try block");
		}
		catch(ArithmeticException ae){
		System.out.println("0____+");
        }
		finally{
		System.out.println("1");
		System.out.println("Back");}
		System.out.println("bad guy hited me");	
    }
 } 
 
 
 
 
class Finally{
	public static void main(String args[]){
	try{
		System.out.println("try block is executed");
		System.out.println(10/0);
	}
	catch(ArithmeticException ae){
		System.out.println("catch block executd");}
    finally{
	System.out.println("finally block is executed");
	}
  }		
}

   public static void main(String[] args){
	System.out.println(methodOne());
	}
	public static int methodOne(){
	try {
		System.out.println(20/10);
		return 111;
	}
	catch(ArithmeticException ae){
	    //System.out.println(20/4);
		return 777;
	}
	finally{
	//System.out.println(30/30);
	return 888;
  }
 }
}

    public static void main(String [] args){
    try {
	  System.out.println("hello");
	  //System.exit(0);
	  }
    catch(ArithmeticException ae){
		System.out.println("hi");
		 System.exit(0);
		 }
	finally {
		System.out.println("draw");
	}
  }
