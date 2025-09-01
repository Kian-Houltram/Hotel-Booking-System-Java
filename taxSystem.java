import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.InputMismatchException;

public class taxSystem {

	private static Scanner console = new Scanner(System.in);
	
	public static void main(String[] args) throws FileNotFoundException {
		
		double taxRate;
		taxRate = 0.20;
		
		System.out.println("Do you wish to specify a custom tax rate? (yes/no)");
		String answer = console.nextLine().toLowerCase();
		//using.toLowerCase() to prevent error when comparing user input to values "yes" or "no".\\
		
		boolean validAnswer;
		validAnswer = false;
		
		//unable to use equals() function against two values so while loop used to validate input.\\
		while (validAnswer == false) {
			if (answer.equals("yes")) { 
				try {
			System.out.println("Enter the custom tax rate:");
			taxRate = console.nextDouble();
			validAnswer = true;
				} catch(InputMismatchException e) {
					System.out.println("Invalid input. Tax rate must be a decimal.");
					console.next();
				}
			//tax rate needs to be between 1 and 0 to be used for multiplication to find a percentage\\ 
			while (taxRate > 1 || taxRate < 0 ){
				try {
				System.out.println("Tax rate must be between 1 and 0.");
				System.out.println("Enter the custom tax rate:");
				taxRate = console.nextDouble();
				}  catch(InputMismatchException e) {
					System.out.println("Invalid input. Tax rate must be a decimal.");
					console.next();
				}
			}
			} else if (answer.equals("no")){
				System.out.printf("The default tax rate is %,.2f.", taxRate);
				validAnswer = true;
			} else {
				System.out.println("Invalid input. (yes/no)");
				answer = console.nextLine().toLowerCase();
			}
		}
		
		FileReader file = new FileReader("rooms.txt");
		Scanner scan = new Scanner(file);
		
		double beforeTaxTotal = 0;
		double afterTaxTotal = 0;
		while (scan.hasNext()) {
		String roomType = scan.next();
		int numOfBookings = scan.nextInt();
		double roomPrice = scan.nextDouble();
		
		double beforeTax;
		beforeTax = (numOfBookings * roomPrice);
		beforeTaxTotal += beforeTax;
		System.out.printf("%nRoom type:%s Bookings:%d Price:£%,.2f", roomType, numOfBookings, roomPrice);
		System.out.printf("%nIncome before tax for %s room bookings is £%,.2f ", roomType, beforeTax);
		double afterTax;
		afterTax = (beforeTax - beforeTax * taxRate);
		afterTaxTotal += afterTax;
		System.out.printf("%nIncome after tax for %s room bookings is £%,.2f ", roomType, afterTax);
		
		}
		
		scan.close();
		
		System.out.printf("%nTotal income before tax: £%,.2f", beforeTaxTotal);
		System.out.printf("%nTotal income after tax: £%,.2f" ,afterTaxTotal);
		
		
		System.exit(0);
	}

}
