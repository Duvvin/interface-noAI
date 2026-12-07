package model.services;

public class PaypalTax implements OnlineServicesTax {
	@Override
	public Double paymentFee(Double amount) {
		return amount * 0.02;
	}
	@Override
	public Double interest(Double amount, Integer months) {
		return amount * (months * 0.01);
	}
}