import java.util.Scanner;
public class Operators {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		System.out.print("Give me a number :");
		int num = in.nextInt();
		
		int sub = num-1;
		int multy = sub*3;
		int add = multy+12;
		int div = add/3;
		int ad1 = div+5;
		int sub1 = ad1-num;
		
		System.out.println("Your soluttion is :" + sub1);
		// TODO Auto-generate;d method stub
//		Have the user enter a number, like 22
//		Subtract one from it,  22 – 1 = 21
//		Multiply it with three. (21 x 3 = 63)
//		Add 12 to this number. (63 + 12 = 75)
//		Divide it with three. (75 / 3 = 25)
//		Now add 5 to the above number. (25 + 5 – 30)
//		Subtract the original number from the sum. (30 – 22 = 8)
//		Print out the solution. It should be 8 no matter what they started with!

	}

}
