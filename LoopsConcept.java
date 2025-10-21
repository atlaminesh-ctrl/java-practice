class LoopsConcept{
static int x=0;
static  int y=0;

public static void main(String srgs[]){
		
	 for(int i=200; i<=500; i++){ 
		 if(i%2==0){
			System.out.println(i + " : Even ");
			x=x+1;
		 } else{
			System.out.print(i +"  : Odd ");
			y++;
		 }
		 
	}
  
  System.out.println();
  System.out.println("even no. count : " +x);
  System.out.println("odd no count : " +y);
 } 
 }