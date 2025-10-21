class Testing{
    static  int a = 20;
        int b = 30;
	static void m1(){
	System.out.println(a);
	//System.out.println(b);
	Testing t1=new Testing();
	//System.out.println(b);
    System.out.println(t1.b);
    }
    public static void main(String args[]){
	m1();
    }
 }