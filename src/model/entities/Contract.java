package model.entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Contract {
	
	private static final DateTimeFormatter fmt =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
	private int number;
	private LocalDate date;
	private double totalValue;
	
	public Contract(int number, LocalDate date, double totalValue) {
		this.number = number;
		this.date = date;
		this.totalValue = totalValue;
	}
	public int getNumber() {
		return number;
	}
	public void setNumber(int number) {
		this.number = number;
	}
	public LocalDate getDate() {
		return date;
	}
	
	public Double getTotalValue() {
		return totalValue;
	}
	@Override
	public String toString() {
		return "Contract [number=" + number + ", date=" + date.format(fmt) + ", totalValue=" + totalValue + "]";
	}
	
	
}
