package week2_assignments;

import java.util.Scanner;

public class checkcharacter {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	String s = sc.nextLine();
    	char ch = sc.next().charAt(0);
    	int count = 0;
        for(int i=0;i<s.length();i++) {
        	char c = s.charAt(i);
        	if(c==ch) count++;
        }
        if(count > 0) System.out.println("The number of times the character o appears in the string is "+count);
        else System.out.println("The character "+ch+" doesn't appear in the string");
    }
}