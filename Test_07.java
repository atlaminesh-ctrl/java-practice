import java.util.Scanner;
class Bike{
private int gear;

public void setGear(int gear) throws IllegalArgumentException{
//this.gear=gear;
if(gear <0 || gear >6){
	throw new IllegalArgumentException ("please enter the gare 0 to 6");
}
this.gear=gear;
}
public int getGear(){
return gear;
}
} 
class Test_07{

public static void main(String[] args){
Bike b1=new Bike();

Scanner scn=new Scanner(System.in);
try{
System.out.println("please enter the gear number = "); 
int gearNumber= scn.nextInt();
b1.setGear(gearNumber);
}catch (IllegalArgumentException e){
System.out.println("Error: "+e.getMessage());
  }
 }
}