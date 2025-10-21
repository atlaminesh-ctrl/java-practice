class BankAccount{
	String bankname;
	String branchname;
	String ifsccode;
	Long   accountnum; 
	String accountholdername;
	double balance;
	long   mobilenum1;
	long   mobilenum2;
//}

//class BankAccountTest{ 
    public static void main(String[] args){
	BankAccount bankAccount1 = new BankAccount();
	//BankAccount bankAccount2 = new BankAccount();
     bankAccount1.bankname="SBI";
     bankAccount1.branchname="Kasibugga";
     bankAccount1.ifsccode="BGU09JYRTO";
     bankAccount1.accountnum=5234568456L;
     bankAccount1.accountholdername="Minesh kumar";
     bankAccount1.balance=7600000.0;
	 bankAccount1.mobilenum1=9013444366L;
	 bankAccount1.mobilenum2=9492623321L;
	 
	System.out.println("bankAccount1.bankname: ...." + bankAccount1.bankname);
	System.out.println("bankAccount1.branchname:..." + bankAccount1.branchname);
	System.out.println("bankAccount1.ifsccode:..." + bankAccount1.ifsccode);
	System.out.println("bankAccount1.accountnum:..." + bankAccount1.accountnum);
	System.out.println("bankAccount1.accountholdername:..." + bankAccount1.accountholdername);
	System.out.println("bankAccount1.balance:..." + bankAccount1.balance);
	System.out.println("bankAccount1.mobilenum1:...." + bankAccount1.mobilenum1);
	System.out.println("bankAccount1.mobilenum2:..." + bankAccount1.mobilenum2);
    }
}