import java.util.Scanner;
public class NestedLoops {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Read in 2 numbers
//		Create a multiplication table based on those.
//		Example: 2,6
//		x	2	3	4	5	6
//		2	4	6	8	10	12
//		3	6	9	12	15	18
//		4	8	12	16	20	24
//		5	10	15	20	25	30
//		6	12	18	24	30	36
		Scanner in = new Scanner(System.in);
		System.out.print("Give me a number :");
		int num1 = in.nextInt();
		
		System.out.print("Give me a number :");
		int num2 = in.nextInt();

        for (int i = 0; i < num1;i++) {
        	
        	for (int t = 0; t<num2; t++) {
        		
        		int num3  = num1*num2;
        		System.out.println(num3);
        		
        	}
        	
        	
        	
        	
        }
		System.out.println("x\t2");
			
	}

}
