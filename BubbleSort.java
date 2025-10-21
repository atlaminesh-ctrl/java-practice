class BubbleSort{
public static void main(String[] args){
	int numArr[]={2,8,6,9,3,1};
	int size= numArr.length;
	int temp=0;
	System.out.print("before swapping the numbers:  ");
	for(int i=0 ; i < size ; i++){		
			System.out.print(numArr[i]+ ",");
	}
			
	for(int i=0 ; i < size ; i++){
		for(int j=0 ; j < size-1 ; j++){
			//System.out.print(numArr[i]+ ",");
			if(numArr[j]>numArr[j+1]){
			
			temp=numArr[j];
			numArr[j]=numArr[j+1];
			numArr[j+1]=temp;
			}
		}// System.out.println("after swapping the number:   ");
	}
	
	System.out.print("After swapping the numbers:  ");
	for(int i=0 ; i < size ; i++){		
			System.out.print(numArr[i]+ ",");
	}
   }
 }