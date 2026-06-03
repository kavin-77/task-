
public class BankAccount {
    int balance = 10000;
	
	public void deposit() {
	    int depositAmount = 2000;
	    int updatedBalance = balance + depositAmount;
	    System.out.println("Current Balance:"+balance);
	    System.out.println("Deposit Amount:"+depositAmount);
	    System.out.println("Updated Balance:"+updatedBalance);
	}
	
	public static void main(String[] args) {
		BankAccount account1 = new BankAccount();
		account1.deposit();
		
	}
}
