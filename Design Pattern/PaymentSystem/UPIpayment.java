package PaymentSystem;

public class UPIpayment implements PaymentStrategy {

	@Override
	public void pay(double amount) {
		System.out.println("Paying through UPI ... ");
		try {
			Thread.sleep(2000);
		}catch(Exception e) {};
		
		System.out.println("Payment Successful ");
	}

}
