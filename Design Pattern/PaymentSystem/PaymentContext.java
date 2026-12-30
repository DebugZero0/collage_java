package PaymentSystem;

import java.util.*;

public class PaymentContext {

	public static void main(String[] args) {
		System.out.println("==== Payment System ====\n");
		System.out.print("1.UPI\n2.Card\nEnter choice:");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		switch (n) {
		case 1:
			UPIpayment up = new UPIpayment();
			up.pay(1500);
			break;
		case 2:
			CardPayment cp = new CardPayment();
			cp.pay(1500);
			break;
		default:
			System.out.println("Wrong choice !");
		}

		sc.close();

	}

}
