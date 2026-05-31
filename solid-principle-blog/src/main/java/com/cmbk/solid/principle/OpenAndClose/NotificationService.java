package com.cmbk.solid.principle.OpenAndClose;

/**
 * @author ChanakaKarunarathna
 */

public interface NotificationService {

	public void sendOTP(String medium);

	public void sendTransactionReport();

}
