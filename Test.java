class Animal{
	void traceAnimal(Object ob){
		if(ob instanceof Animal){
			System.out.println("Animal Object is captured");
		} else if (ob instanceof Test) {
			System.out.println("Test Object is captured");
		}else{	
			System.out.println("other Object");
		}
	}
}

class Test{
	public static 	void main(String args[]){
		Object a1= new Animal();
		
		System.out.println("Class Main Animal Object check ::: " + (a1 instanceof Animal));		
		
		System.out.println("Class Main Test Object check :::  " + (a1 instanceof Test));		
		
		//a1.traceAnimal(a1);
		
		Test t1 = new Test();
		//a1.traceAnimal(t1);
	}
}