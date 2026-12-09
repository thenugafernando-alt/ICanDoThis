import java.util.Scanner;

public class ArraysPractice {

	public static void main(String[] args) {

		// TODO Auto-generated method stub
//		Ask the user for a size. Create an array of doubles.
//		Loop through and read in values for the elements of the array
//		Print out the max, the minimum, the average from the array.
//		Sort the array.
//		Print out the elements in sorted order.

		Scanner in = new Scanner(System.in);
		System.out.println("Give me a size for an array");
		int size = in.nextInt();

		double[] dobsize = new double[size];

		for (int i = 0; i < dobsize.length; i++) {

			System.out.print("Enter a number : ");
			dobsize[i] = in.nextDouble();

		}

		double max = dobsize[0];
		double min = dobsize[0];
		double sum = 0;

		for (int u = 0; u < dobsize.length; u++) {
			if (dobsize[u] > max) {
				max = dobsize[u];
			}
			if (dobsize[u] < min) {
				min = dobsize[u];
			}
			sum += dobsize[u];

		}double avarage = sum/dobsize.length;
		
		System.out.println("Maximum : "+ max);
		System.out.println("Minimum : "+ min);
		System.out.println("Avarage : "+ avarage);
		
		
		for(int k = 0;k < dobsize.length; k++) {
			
			
			
		}
	}

}
