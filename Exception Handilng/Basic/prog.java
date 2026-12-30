package Basic;

public class prog {

	public static void main(String[] args) {
		int arr[]= {1,2,3,5};
		int b=0;
		
		try {
			
			System.out.println(arr[5]);
			int result =arr[3]/b;
			
		}catch(ArithmeticException e) {
			System.out.println("Math ERROR: cannot divide by zero");
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Index Error: ArrayIndexOutOfBoundsException");
		}catch(Exception e) {
			System.out.println("Error:"+e.getMessage());
		}
		
	}

}
// Multiple catch statement
