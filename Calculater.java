import java.util.Scanner;
class Calculater {

 public static int add(int a,int b) {
 int c = a+b;
 return c;
 }
 
 public static int sub(int a ,int b){
 int c = a-b;
 return c;
}

public static int mult(int a,int b){
int c = a*b;
return c;
}

public static int divd(int a,int b){
int c = a/b;
return c;
}

public static void main(String []args){
    System.out.println("please select below operation");
    System.out.println("1: add");
    System.out.println("2: substraction");
    System.out.println("3: multiplication");
    System.out.println("4: division");
    Scanner sc = new Scanner(System.in);
    System.out.print("please eneter the value : ");
    int c = sc.nextInt();
    System.out.println("Enter the first value : ");
    int x = sc.nextInt();
    System.out.println("Enter the second value : ");
    int y = sc.nextInt();
    switch (c){
    case 1:
    System.out.println("sum of " + x +"+"+ y + "=" + add(x,y));
    break;
    case 2:
    System.out.println("substraction of "+ x + "-"+ y +" = " + sub(x,y));
    break;
    case 3:
    System.out.println("multiplication of " + x + "*" + y+ "=" + mult(x,y));  
    break;
    case 4:
     System.out.println("division of "+ x + "/"+ y + "=" + divd(x,y));   
    break;
    default:
    System.out.println("user enter wrong operation");
}
}
}
