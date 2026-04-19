package atm;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class AtmOperationimplement implements atminterface {

	atm atm = new atm();
	Map<Double,String> MiniStatement = new HashMap<>();
	public void viewBalance() {
		System.out.println("AvailableBalance:"+atm.getBalance());
		
	}

	
	public void withdrawAmount(double withdrawAmount) {
		if(withdrawAmount%500==0) {
			if(withdrawAmount<=atm.getBalance()) {
				System.out.println("collect the cas "+withdrawAmount);
				atm.setBalance(atm.getBalance()-withdrawAmount);
				MiniStatement.put(withdrawAmount, "Amount withdrawn");
				viewBalance();
				
				
			}else {
				System.out.println("insufficient balance");
			}
			
		}
		else {
			System.out.println("enter the amount in terms of 500");
		}
	}

	
	public void depositAmount(double depositAmount) {
		System.out.println("depositedAmount is :"+depositAmount);
		atm.setBalance(atm.getBalance()+ depositAmount);
		MiniStatement.put(depositAmount,"Deposited Successfully");
		viewBalance();
	}

	
	public void viewMiniStatement() {
		Set<Double> set =MiniStatement.keySet();
		for(double d:set) {
			System.out.println(d+"="+MiniStatement.get(d));
			
		}
		
		
	}

}
