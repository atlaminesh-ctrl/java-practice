class StudentArraySorting{
	public static void main(String[] args){
		 String[] namePool = {
            "Aarav", "Riya", "Rahul", "Ananya", "Vihan",
            "Diya", "Arjun", "Sneha", "Vivaan", "Isha",
            "Karan", "Meera", "Lakshya", "Neha", "Kabir",
            "Anika", "Sai", "Aisha", "Dev", "Pooja",
            "Reyansh", "Tara", "Krishna", "Naina", "Ojas",
		    "Pari", "Rohan", "Shreya", "Tanvi", "Yash"
		 };
		 String tempStr = null;
		 System.out.println("Before sorting student names : " +namePool );
		 for(int i=0;i<namePool.length;i++){
			 System.out.print(namePool[i] + ",");
	        for (int j=0;j<namePool.length;j++){
				if(namePool[i].compareTo(namePool[j]) >0){
					tempStr=namePool[i];
					namePool[i]=namePool[j];
					namePool[j]=tempStr;
				}
			}
	    }
		System.out.println("After sorting student names : ");
		
	}
}