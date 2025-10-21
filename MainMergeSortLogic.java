public class MainMergeSortLogic{
	
    public static void main(String args[])
    {   	
    	// merge sort = recursively divide array in 2, sort, re-combine
    	// run-time complexity = O(n Log n)
    	// space complexity    = O(n)
    	
        int[] array = {8, 2, 5, 3, 4, 7, 6, 1};
        
        mergeSort(array);
        
        for(int i = 0; i < array.length; i++){
            System.out.print(array[i]+ " ");
        }
    }

	private static void mergeSort(int[] array) {
		System.out.println("-------------------------------------------------------");
		int length = array.length;
		if (length <= 1) {
			System.out.println("Inside If");
			return; //base case
		}
		
		int middle = length / 2;
		int[] leftArray = new int[middle];
		int[] rightArray = new int[length - middle];
		
		int i = 0; //left array
		int j = 0; //right array
		
		for(; i < length; i++) {
			if(i < middle) {
				leftArray[i] = array[i];
			}
			else {
				rightArray[j] = array[i];
				j++;
			}
		}
		
		(leftArray);
		mergeSort(rightArray);
		
		merge(leftArray, rightArray, array);
		
		System.out.println();
		for(int z = 0; z < array.length; z++){
            System.out.print("After Sorting Array:" +  array[z]+ " ");
        }
		System.out.println();
		System.out.println();
	}
	
	private static void merge(int[] leftArray, int[] rightArray, int[] array) {
		for(int z = 0; z < leftArray.length; z++){
            System.out.print("leftArray Array:" +  leftArray[z]+ " ");
        }
		System.out.println();
		for(int z = 0; z < rightArray.length; z++){
            System.out.print("rightArray Array:" +  rightArray[z]+ " ");
        }
		System.out.println();
		for(int z = 0; z < array.length; z++){
            System.out.print("Actual Array:" +  array[z]+ " ");
        }
		
		
		
		int leftSize = array.length / 2; //1
		int rightSize = array.length - leftSize;//1
		int i = 0, l = 0, r = 0; //indices
		
		//check the conditions for merging
		while(l < leftSize && r < rightSize) {
			if(leftArray[l] < rightArray[r]) {
				array[i] = leftArray[l];
				i++;
				l++;
			}
			else {
				array[i] = rightArray[r];
				i++;
				r++;
			}
		}
		while(l < leftSize) {
			array[i] = leftArray[l];
			i++;
			l++;
		}
		while(r < rightSize) {
			array[i] = rightArray[r];
			i++;
			r++;
		}
	}
}