class Room{
 private double l;
 private double b;
 
 public void setL(double l){
 this.l=l;
 }

 public void setB(double b){
 this.b=b;
 }
 
 public double getL(){
 return l;
 }

 public double getB(){
 return b;
 }

public void findArea(){
System.out.println("area: "+(l*b));
}

public void findPerameter(){
System.out.println("parameter: " + (2 * (l+b)));
}

public void display(){
System.out.println("length: "+l);
System.out.println("breadth: "+b);
 }
}

class Building{
public static void main(String[] args){
Room r1=new Room();

System.out.println("r1.values");

r1.display();
System.out.println();

r1.setL(21.3);
r1.setB(22.3);

r1.findArea();
r1.findPerameter();

r1.display();
System.out.println( r1.getL()+"  "+ r1.getB());
 }
}













