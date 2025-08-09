package lab;
import java.util.Scanner;
public class StringMethod {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any string");
		String input=sc.nextLine();
		System.out.println("Enter which character to be displayed");
		int n=sc.nextInt();
		System.out.println("Character to index:- "+input.charAt(n));
		System.out.println("Length of the string:- "+input.length());
		System.out.println("UpperCase:- "+input.toUpperCase());
		System.out.println("LowerCase:- "+input.toLowerCase());
		System.out.println("Substing of the string:- "+input.substring(2,3));
		System.out.println("Contains:-  "+input.contains("input"));
		System.out.println("Replace:- "+input.replace('a','x'));
	}

}
