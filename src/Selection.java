import java.util.Scanner;

public class Selection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Read in a number. Calculate the tax based on the following
//		15% on the first $49,020
//		20.5% on the portion over $49,020 up to $98,040
//		26% on the portion over $98,040 up to $151,978
//		29% on the portion over $151,978 up to $216,511
//		33% on the portion over $216,511

//		Example: User enters 220,000. Tax = (0.15*49,020) + (0.205*(98040-49020)) + (0.26*(151978-98040)) + (0.29*(216511-151978)) + (0.33*(220000-216511)) = 7353 + 10049.10 + 14023.88 + 18714.57 + 1151.37 = $51,291.92
		Scanner in = new Scanner(System.in);
		System.out.print("Give me a number for make tax :");
		int salary = in.nextInt();

		if (salary < 49020) {

			int tax = salary / 100 * 15;
			System.out.println("Your tax amount is :" + tax);
			
		} else if (salary > 48020 && salary <= 98040) {
			
			double tax2 = (0.15 * 49020) + (0.205 * (98040 - 49020));
			System.out.println("Your tax amount is :" + tax2);

		} else if (salary > 98040 && salary <= 151978) {

			double tax3 = (0.15 * 49020) + (0.205 * (98040 - 49020)) + (0.26 * (151978 - 98040));
			System.out.println("Your tax amount is :" + tax3);

		} else if (salary > 151978 && salary <= 216511) {

			double tax4 = (0.15 * 49020) + (0.205 * (98040 - 49020)) + (0.26 * (151978 - 98040))
					+ (0.29 * (216511 - 151978));
			System.out.println("Your tax amount is :" + tax4);
			
		} else if (salary > 216511) {

			double tax5 = (0.15 * 49020) + (0.205 * (98040 - 49020)) + (0.26 * (151978 - 98040))
					+ (0.29 * (216511 - 151978)) + (0.33 * (220000 - 216511));
			System.out.println("Your tax amount is :" + tax5);
		}
	}
}