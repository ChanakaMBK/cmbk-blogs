package com.cmbk.solid.principle.DependancyInversion;

/**
 @author ChanakaKarunarathna
*/

public class DebitCard implements CardTransactionInterface {

	@Override
	public void doTransaction(long amount) {
		System.out.println(amount + "Do transaction using Debit card");
	}

}
