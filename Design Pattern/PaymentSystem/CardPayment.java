package PaymentSystem;

public class CardPayment implements PaymentStrategy{


	@Override
	public void pay(double amount) {
		System.out.println("Paying through card ... ");
		try {
			Thread.sleep(2000);
		}catch(Exception e) {};
		
		System.out.println("Payment Successful ");
		
	}

}
