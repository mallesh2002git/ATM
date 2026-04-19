package atm;

import java.util.Scanner;

public class UserInterface {
	private static int status;
  public static void main(String[] args) {
	  AtmOperationimplement imp=new AtmOperationimplement();
	  Scanner scan = new Scanner(System.in);
	  int atmnumber=1234567;
	  int atmpin=123;
	  System.out.println("WELCOME TO THE ATM MACHINE");
	  System.out.println("ENTER THE ATM NUMBER");
	  int atmnum2=scan.nextInt();
	  System.out.println("ENTER THE ATM PIN");
	  int atmpin2=scan.nextInt();
	  if(atmnumber==atmnum2 && atmpin==atmpin2) {
		  while(true) {
		  System.out.println( " 1.viewavailable\n 2.withdrawamount\n 3.depositamount\n 4.viewministatement\n 5.exit");
		  System.out.println("enter the choice:");
		  int ch=scan.nextInt();
		  if(ch==1) {
			  imp.viewBalance();
		  }
		  else if(ch==2) {
			  System.out.println("enter the amount to withdraw");
			  double withdraamount=scan.nextDouble();
			  imp.withdrawAmount(withdraamount);
			  
			  
		  }
		  else if(ch==3) {
			  System.out.println("enter the amount to deposit");  
			  double depositAmount=scan.nextDouble();
			  imp.depositAmount(depositAmount);
		  }
		  else if(ch==4) {
			  imp.viewMiniStatement();
		  }
		  else if(ch==5) {
			  System.out.println("collect your atm card\n thank you");
			  System.exit(status);
		  }
		  }
	  }else {
		  System.out.println("incorrect atm number or pin");
	  }
  }
}
