package lab;
//import java.util.Scanner;
public class TwoStrings {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Scanner sc=new Scanner(System.in);
		//System.out.println("ENTER A STRING 1");
		String str1="Hello";
		//System.out.println("ENTER A STRING 2");
		String str2=new String("Hello");
		
		if(str1.equals(str2)) {
			System.out.println("Strings are EQUAL");
		}else {
			System.out.println("Strings are NOT EQUAL");
		}
		
		if(str1 == str2) {
			System.out.println("Strings are equal");
		}else {
			System.out.println("Strings are not equal");
		}
		//sc.close();
		
	}

}
