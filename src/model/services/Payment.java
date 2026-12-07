package model.services;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import model.entities.Contract;

public class Payment {
	
	private static final DateTimeFormatter fmt =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");
	
	private Integer months;
	private Contract contract;
	private OnlineServicesTax ost;
	
	public Payment(Integer months, Contract contract, OnlineServicesTax ost) {
		this.months = months;
		this.contract = contract;
		this.ost = ost;
	}

	public LocalDate getDate(Contract contract) {
		return contract.getDate();
	}

	public Contract getContract() {
		return contract;
	}

	public OnlineServicesTax getOst() {
		return ost;
	}
	
	public Double genValue() {
		return (contract.getTotalValue() + ost.interest(contract.getTotalValue(), months) + ost.paymentFee(contract.getTotalValue())) / months;
	}
	
	public void geraParcela() {
		double parcela = this.genValue();
		System.out.println("Parcelas: ");
		for(int i=1; i<=months;i++) {
			LocalDate nextDate = contract.getDate().plusMonths(i);
			
			System.out.printf("Data: %s // Valor: R$ %.2f%n", nextDate.format(fmt), parcela);
		}
		
	}
}