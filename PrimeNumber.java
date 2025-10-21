class PrimeNumber{
	public static void main(String args[]){
		for(int i =1; i<=200; i++){
			boolean isPrime=true;
			if(i==1){
				isPrime=false;
			}
			for(int num=2; num<=i/num; num++){	
				if(i%num==0){
					isPrime=false;
					break;
				}
			}
			if(isPrime){
				System.out.print(i+ ", ");
			}
		}
	}
  }
