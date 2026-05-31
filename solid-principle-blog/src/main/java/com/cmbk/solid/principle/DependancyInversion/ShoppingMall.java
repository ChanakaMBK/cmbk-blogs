package com.cmbk.solid.principle.DependancyInversion;

/**
 * @author ChanakaKarunarathna
 */

public class ShoppingMall {

	private CardTransactionInterface card;

	public ShoppingMall() {
	}

	public ShoppingMall(CardTransactionInterface card) {
		this.card = card;
	}

	public void doPurchaseSomthing(long amount) {
		card.doTransaction(amount);
	}

	public static void main(String args[]) {
		
		CardTransactionInterface card = new CreditCard();
		ShoppingMall mall = new ShoppingMall(card);
		mall.doPurchaseSomthing(5000);

	}

}
