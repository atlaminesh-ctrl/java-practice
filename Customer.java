class Customer{

 String customerName;
 int    customerId;
 long   customerPhoneNum;

	public Customer(String customerName, int customerId,long customerPhoneNum ){
		this.customerName = customerName;
		this.customerId = customerId;
		this.customerPhoneNum =customerPhoneNum;
		   
	}
	public static void main(String[] args){
		Customer c1 = new Customer("minesh",2345,7013444l);
		System.out.println(c1 + "........" + c1.customerName + "......" + c1.customerId + "........" + c1.customerPhoneNum);
		Customer c2 = new Customer("abhi",12345,9876543L);
		System.out.println(c2 + "........" + c2.customerName + "......" + c2.customerId + "........" + c2.customerPhoneNum);
	}
}