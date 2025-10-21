class Finally_1 {
    public static void main(String[] args) {
        try {
            int i = 10 / 0;
			int c=i;
        } catch (Exception ae) {
			
            System.out.println("  ");
			System.out.println(11 / 11);
		throw new RuntimeException("i am throwing exception");
		}
        finally {
            int s = 12 / 6;
            System.out.println(12 / 6);
			throw new RuntimeException("i am throwing exception");
        }
    
            //System.out.println(1);
        }
    }
class Finally_1 {
public static void main(String args[]){
    System.out.println("a");
   
   try{ 
   System.out.println(10/0);
   }
   
   catch(ArithmeticException ae){
	   System.out.println(10/1);
   }
	System.out.println(1/1);
 }
}
class Finally_1 {
public static void main(String args[]){
	System.out.println(10);
	try {
		System.out.println(10/0);
	}
catch(Exception e){This is wrong because,Always we want to write child class before the super class in exception handling in multiple when  catch blocks are present}
	{
		System.out.println(12/1);
	}
	
	catch (ArithmeticException){this statement is also false because,no two same exceptions present in catch blocks are written in a program.}
System.out.println(9/3);}

	
    catch(ArithmeticException ae){
		System.out.println(11/1);
	}
    catch(Exception e)
	{
		System.out.println(12/12);
	}
  }
}
