package lab;
import java.util.Scanner;
public class MaxAndMinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number of values in an array");
		int n=sc.nextInt();
		int values[]=new int[n];
		System.out.println("enter the arrya elements ");
		for(int i=0;i<n;i++) {
			values[i]=sc.nextInt();
		}
		int min=values[0];
		int max=values[0];
		for(int i=1;i<values.length;i++) {
			if (values[i] < min) {
                min = values[i];
            }
            if (values[i] > max) {
                max = values[i];
            }
		}
		System.out.println("Minimum value in the array: " + min);
        System.out.println("Maximum value in the array: " + max);

        sc.close();
	}

}
