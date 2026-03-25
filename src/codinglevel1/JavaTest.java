package codinglevel1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class JavaTest {

	public static void main(String[] args) {
		revereString1("atul gupta");
		revereString2("nitingupta");
		
		swapTwoumber(32, 56);
		
		System.out.println( isPrime(231));
		
		
		System.out.println(isPalindrome("nitin"));
		
		printfibonacci(15);
		
		System.out.println(	getFibonacciNumber(5));

	}
	
	
	
	//Q #1) Write a Java Program to reverse a string without using String inbuilt function. 
	
	
	public static void revereString1(String str) {
		String result="";
		for(int i=str.length()-1;i>=0;i--) {
			result = result +str.charAt(i);
		}
		System.out.println(result);
	}
	
	public static void revereString2(String str) {
		char[] arr= str.toCharArray();
		
		int start=0;
		int end=arr.length-1;
		
		while(start<=end) {
			char temp = arr[start];
			arr[start]= arr[end];
			arr[end]= temp;
			
			start++;
			end --;
		}
		
		System.out.println(new String(arr));
		
		
	}
	
	
	//Q #2) Write a Java Program to swap two numbers without using the third variable
	
	
	public static void swapTwoumber(int a, int b) {
		a= a+b;
		b=a-b;
		a=a-b;
		System.out.println(a+", "+b);
	}
	
	
	//Q 3) Write a Java Program to iterate HashMap using While and advance for loop.
	
	
	public static void mapIterate() {
		Map <String, String> map = new HashMap<>();
		
		Iterator<Map.Entry<String,String>> iteator = map.entrySet().iterator();
		
		while(iteator.hasNext()) {
			Map.Entry<String,String> entry= iteator.next();
			System.out.println(entry.getKey()+"   "+ entry.getValue());
		}
	}
	
	
	//Q #4) Write a Java Program to find whether a number is prime or not in the most efficient way?
	
	public static boolean isPrime(int x) {
		 if (x <= 1) return false;
		    if (x == 2) return true;
		    if (x % 2 == 0) return false;

		    for (int i = 3; i * i <= x; i += 2) {
		        if (x % i == 0) {
		            return false;
		        }
		    }
		    return true;
	}
	
	//Q #6) Write a Java Program to find whether a string or number is palindrome or not. 
	
	
	public static boolean isPalindrome(String str) {
		int start =0;
		int end =str.length()-1;
		
		while(start<end) {
			if(str.charAt(start)!= str.charAt(end)) {
				return false;
			}
			start++;
			end--;
		}
		
		return true;
		
	}
	
	// Q #7) Write a Java Program for the Fibonacci series in recursion. 
	
	
	public static int getFibonacciNumber(int x) {
		if(x<=1) {
			return x;
		}
		return getFibonacciNumber(x-1)+getFibonacciNumber(x-2);
	}
	
	
	
	public static void printfibonacci( int x) {
		List<Integer> list = new ArrayList<>();
		
		int a=0;
		int b=1;
		
		list.add(a);
		list.add(b);
		
		for(int i=0;i<x-2;i++) {
			int c= a+b;
			list.add(c);
			a=b;
			b=c;
		}
		System.out.println(list);
		
	}
	
	// Q #10) Write a Java Program to find the second-highest number in an array.
	
	
	public static int secondHighet(int arr[]) {
		int higest= Integer.MIN_VALUE;
		int secHigehts= Integer.MIN_VALUE;
		
		for(int num : arr) {
			if(num>higest) {
				secHigehts = higest;
				higest= num;
			}else if(num>secHigehts && num!= higest) {
				secHigehts= num;
			}
			
		}
		
		return secHigehts;
		
	}
	
	
	
	//Q #11) Write a Java Program to check Armstrong number. 
	 
	public boolean isArmstrong(int number) { 
		int original = number, sum = 0; 
		int digits = String.valueOf(number).length(); 
		while (number > 0) { 
			int digit = number % 10; 
			sum += Math.pow(digit, digits); 
			number /= 10; 
	 
		} 
		return sum == original; 
	}

}
