package com.cmbk.solid.principle.SingleResponsibility;

/**
 @author ChanakaKarunarathna
*/

public class LoanService {
	
	public void getLoanInfo(String loantype) {
		if("homeloan".equalsIgnoreCase(loantype)) {
			// Home loan related logic
		}
		
		if("personalloan".equalsIgnoreCase(loantype)) {
			// Personal loan related logic
		}
		
		if("educationloan".equalsIgnoreCase(loantype)) {
			// Education loan related logic
		}
	}

}
