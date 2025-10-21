class ArrayNumber{
	public static void main(String[] args){
	    float[] priceArr = new float[10];
		for(int i=0; i<priceArr.length; i++){
			float temp = i;
			priceArr[i] = temp+0.5F;
			System.out.println(priceArr[i]);	
		}
		
   			
    } 
}
