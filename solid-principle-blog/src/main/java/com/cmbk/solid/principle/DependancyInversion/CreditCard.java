package com.cmbk.solid.principle.DependancyInversion;

/**
 * @author ChanakaKarunarathna
 */

public class CreditCard implements CardTransactionInterface {

	@Override
	public void doTransaction(long amount) {
		System.out.println(amount + "Do transaction using Credit card");
	}

}
