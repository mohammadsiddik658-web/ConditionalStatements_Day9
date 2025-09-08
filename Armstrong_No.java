package com.codegnan.controlstatements;
import java.util.Scanner;
public class Armstrong_No {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);
int num=sc.nextInt();
int c=0;
int sum=0;
int temp=num;
while(temp>0) {
	c++;
	temp/=10;
}temp=num;
while(temp>0) {
	int r =  temp%10;
	sum+=(int)Math.pow(r, c);
	temp/=10;
}if(sum==num) {
	System.out.println("Armstrong");
}else {
	System.out.println("Not Armstrong");
}sc.close();
	}

}
