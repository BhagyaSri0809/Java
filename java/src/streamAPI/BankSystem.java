package streamAPI;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class BTransactions {
	String transactionID;
	String type;
	double amount;

	public BTransactions(String transactionID, String type, double amount) {
		this.transactionID = transactionID;
		this.type = type;
		this.amount = amount;
	}

	public String getTransactionID() {
		return transactionID;
	}

	public String getType() {
		return type;
	}

	public double getAmount() {
		return amount;
	}

	@Override
	public String toString() {
		return transactionID + "->" + amount;
	}
}

public class BankSystem {

	public static void main(String[] args) {
		List<BTransactions> transactions = new ArrayList<>();
		transactions.add(new BTransactions("T1", "CREDIT", 12000));
		transactions.add(new BTransactions("T2", "DEBIT", 5000));
		transactions.add(new BTransactions("T3", "CREDIT", 8000));
		transactions.add(new BTransactions("T4", "CREDIT", 15000));

		System.out.println("Credit transactions: ");
		transactions.stream().filter(t -> t.getType().equals("CREDIT")).forEach(System.out::println);

		System.out.println("\nTransactions > 10000: ");
		transactions.stream().filter(t -> t.getAmount() > 10000).forEach(System.out::println);

		System.out.println("\nInvalid credits: ");
		transactions.stream().filter(t -> t.getType().equals("CREDIT") && t.getAmount() > 10000)
				.forEach(System.out::println);

		double totalCredits = transactions.stream().filter(t -> t.getType().equals("CREDIT"))
				.mapToDouble(BTransactions::getAmount).reduce(0, Double::sum);
		System.out.println("Total credit: " + totalCredits);

	}

}
