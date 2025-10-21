import java.util.Scanner;
class Animals{

	public static void main(String[] args){
		System.out.println(" please enter the animal name : ");
		Scanner sc = new Scanner(System.in);
		String animalType = sc.nextLine();
		//System.out.println("animalType : " + animalType);
		if(animalType.equals("cat")){
			System.out.println(" meow meow : ");
		}else{
			System.out.println(" not an animal: ");
		}
	}
	
	
	
}
