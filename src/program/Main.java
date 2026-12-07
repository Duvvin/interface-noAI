package program;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import model.entities.Contract;
import model.services.OnlineServicesTax;
import model.services.Payment;
import model.services.PaypalTax;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		try {
			DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			
			System.out.println("Entre com as informações do contrato: ");
			System.out.println("Número do contrato: ");
			int number = sc.nextInt();
			sc.nextLine();
			
			System.out.println("Data da contratação: ");
			LocalDate date = LocalDate.parse(sc.nextLine(), fmt);
			
			System.out.println("Valor do contrato: ");
			double totalValue = sc.nextDouble();
			
			System.out.println("Quantas parcelas: ");
			int months = sc.nextInt();
			sc.nextLine();
			
			System.out.println("Qual serviço deseja usar ? (PP): ");
			String service = sc.nextLine();
			OnlineServicesTax taxService = switch(service) {
				case "PP" -> new PaypalTax();
				default -> throw new IllegalArgumentException (
						"Serviço não encontrado: " + service
					);
			};
			
			Contract contract = new Contract(number, date, totalValue);
			
			System.out.println(contract);
			
			Payment payment = new Payment(months, contract, taxService);
			
			payment.geraParcela();
			
			
		} catch (Error e) {
			System.out.println("Deu erro: " + e);
		}
		

	}

}
