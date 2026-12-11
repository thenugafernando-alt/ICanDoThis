import java.util.Scanner;
public class Variables {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Read in 1 integer
		//Read in 1 double
		//Read in 1 String
		//Convert the double to an integer, save it in a new variable
		//Switch the two integer values
		//Change the String to uppercase
		//Print out the first three characters of the string, a new line, and then the rest of the string
		
		Scanner in = new Scanner(System.in);
		System.out.print("Give me a number :");
		int num = in.nextInt();
		
		System.out.print("Give me a decimal number :");
		double deci = in.nextDouble();
		
		System.out.print("Give me a word :");
		String word = in.next();

		
		int result = (int) deci;
		
		
		String newstr = word.toUpperCase();

		String new2 = newstr.substring(0, 3);
		System.out.println (new2);
		String newst = (int)
		
		}
	}