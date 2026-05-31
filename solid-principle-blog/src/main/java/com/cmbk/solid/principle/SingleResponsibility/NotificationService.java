package com.cmbk.solid.principle.SingleResponsibility;

/**
 * @author ChanakaKarunarathna
 */

public class NotificationService {

	public void sendOTP(String medium) {
		if("email".equalsIgnoreCase(medium)) {
			// Write email related logic
			// Use JavaMailSender API
		}
		
		if("mobile".equalsIgnoreCase(medium)) {
			//Write mobile related logic here
			//Use Tiwilio API
		}
	}

}
