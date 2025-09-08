package com.codegnan.controlstatements;
import java.util.Scanner;
public class Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);
System.out.println("Enter Number :");
int n = sc.nextInt();int s = 0;int q = n;
if(n<=0) {
	n=n*-1;
}
while(n!=0) {
	int m = n%10;
	s =(s*10+m);
	n/=10;
}System.out.println("Reverse of "+q+" is "+s);
sc.close();
	}

}
