package lab_3;
import java.util.Scanner;
public class Palindrome_num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		String name=sc.nextLine();
		StringBuilder sb=new StringBuilder(name);
		String reversed=sb.reverse().toString();
		if(name.equals(reversed)) {
			System.out.println("It is a palindrome");
		}else {
			System.out.println("It is not a plaindorme");
		}
		sc.close();
	}

}
