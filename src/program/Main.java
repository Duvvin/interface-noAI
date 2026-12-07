package program;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

import model.entities.Contract;
import model.services.OnlineServicesTax;
import model.services.Payment;
import model.services.PaypalTax;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		
		try (Scanner sc = new Scanner(System.in)) {
			DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/uuuu")
			        .withResolverStyle(ResolverStyle.STRICT);
			
			System.out.println("Entre com as informações do contrato: ");
			System.out.println("Número do contrato: ");
			int number = sc.nextInt();
			sc.nextLine();
			
			System.out.println("Data da contratação: ");
			LocalDate date = LocalDate.parse(sc.nextLine(), fmt);
			
			System.out.println("Valor do contrato: ");
			double totalValue = sc.nextDouble();
			
			if (!Double.isFinite(totalValue) || totalValue <= 0) {
			    System.out.println("O valor do contrato deve ser um número positivo.");
			    return;
			}
			
			System.out.println("Quantas parcelas: ");
			int months = sc.nextInt();
			sc.nextLine();
			
			if (months <= 0) {
			    System.out.println("A quantidade de parcelas deve ser maior que zero.");
			    return;
			}
			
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
			
			
		} catch (DateTimeParseException e) {
		    System.out.println("Digite uma data válida no formato dd/MM/yyyy.");
		} catch (InputMismatchException e) {
		    System.out.println("Digite os números nos campos numéricos. Use ponto para decimais.");
		} catch (IllegalArgumentException e) {
		    System.out.println(e.getMessage());
		}
		

	}

}
