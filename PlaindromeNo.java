package com.codegnan.controlstatements;
import java.util.Scanner;
public class PlaindromeNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int p =n;
int r =0;int m;
while(n>0) {
	m=n%10;
	r=r*10+m;
	n/=10;
}if(p==r)
	System.out.println("Palindrome");
else
	System.out.println("Not Palindrome");
sc.close();
	}

}
