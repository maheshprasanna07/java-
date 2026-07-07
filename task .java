1.
package task2;
import java .util.Scanner;
public class length {

	public static void main(String[] args) {
		  Scanner sc = new Scanner (System.in);
		  
		  
		  System.out.println("enter the length");
		  int a= sc.nextInt();
		  
		  System.out.println("enter the breath");
		  int b= sc.nextInt();
		  
		  if (a==b) {
			  System.out.println("it is a square");
		  } 
		  else 
			  {
			  
			  System.out.println("it is a rectangle");
			  }
			 
		  }
		  
	}

2.
package task3;
import java .util.Scanner;
public class task3 {

	public static void main(String[] args) {
		 Scanner sc = new Scanner (System.in);
		 
		 System.out.println("enter the number : ");
		  int a= sc.nextInt();
		  
		  int square = a * a ;
		  if(square> 50) 
		  {
			  System.out.println("square is above 50 ");
		  }
		  else {
			  System.out.println("square is below 50  ");
		  }
		  

	}

}

3.
package task4;
import java .util.Scanner;
public class task4 {

	public static void main(String[] args) {
		 Scanner sc = new Scanner (System.in);
//		 
//		 System.out.println(" enter the second  number :");
//		 int a = sc.nextInt();
//		 System.out.println(" enter the second  number :");
//		 int b= sc.nextInt();
//		 
//		 int c = a-b ;
//		 
//		 if (c == 0) {
//			 System.out.println("  the difference is 0");
//		 }
//		 else
//		 {
//			 System.out.println(" the difference is not 0");
//		 }
//		---- 
//		 System.out.println(" enter the number :");
//		 int a = sc.nextInt();
//		 
//		 if(a % 10 == 0 && a % 5 == 0) 
//		 {
//			 System.out.println(" the number div  by 10 and 5 ");
//			 
//		 }
//		 else {
//			 System.out.println(" the number not div  by 10 and 5 ");
//		 }
		 
		 
		 System.out.println(" enter the two digit   number :");
	     int a = sc.nextInt();
	     
	     int b = a / 10 ;
	     int c = a % 10 ;
	     
	     if(b > c ) {
	    	 System.out.println(" biggest digit = " + b);	 
	     }
	     else 
	     {
	    	 System.out.println(" biggest digit = " + c); 
	     }
	}

} 



