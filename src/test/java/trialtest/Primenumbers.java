package trialtest;

import java.util.Scanner;

public class Primenumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan =new Scanner(System.in);
		System.out.println("Enter a number");
		int number=scan.nextInt();
		if(isprime(number))
		{
			System.out.println(number+"is a prime number");
		}
		else
		{
			System.out.println(number+"is not a prime number");
		}
		
	}
	public static boolean isprime(int num)
	{
		for(int i=2;i<=num/2;i++)
		{
			if(num%i==0)
			{
				return false;
			}
		}
	
	return true;

}}
