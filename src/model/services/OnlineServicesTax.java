package model.services;

public interface OnlineServicesTax {
	
	Double paymentFee(Double amount);
	Double interest(Double amount, Integer months);
}
