import java.util.Arrays;
class Sort{
public static void main(String[] args){
	int arr[]={8,6,1,9,3,2};
	int size=arr.length;
	int temp=0;
	System.out.println("before array is sorted :  "+ arr);
	for(int i=0;i<size;i++){
		
		for(int j=0;j<size;j++){
			/*if(arr[j]>arr[j+1]){
				temp=arr[j];
				arr[j]=arr[j+1];
				arr[j+1]=temp;
			}*/
			System.out.print(arr[i] + "......" + arr[j]);
			System.out.println();
		}
		System.out.println("-----------------------------------");
	}
  System.out.println("array is sorted :   " + arr);
 }
}