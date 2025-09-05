import java.util.*;



public class First {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter the first course average: ");
		int num1 = sc.nextInt();
		
		System.out.println("Enter the second course average: ");
		int num2 = sc.nextInt();
		
		System.out.println("Enter the third course average: ");
		int num3 = sc.nextInt();
		
		System.out.println("Enter the fourth course average: ");
		int num4 = sc.nextInt();
		
		System.out.println("Enter the fifth course average: ");
		int num5 = sc.nextInt();
		
		System.out.println("Enter the sixth course average: ");
		int num6 = sc.nextInt();
		
		int avg;
		
		avg = (num1 + num2 + num3 + num4 + num5 + num6) / 6;
		
		System.out.println("The average of these courses is "+ avg);
		
		sc.close();
		
		
	}
}