import java.util.Scanner;

public class SimpleCalculator{
	public static void main(String [] args){
		Scanner in = new Scanner (System.in);
		
		double num1,num2,result;
		char op;
		
		System.out.print("Enter first number: ");
		num1 = in.nextDouble();
		
		System.out.print("Enter operator (+, -, *, /): ");
        op = in.next().charAt(0);
		
		System.out.print("Enter second number: ");
        num2 = in.nextDouble();
		
		switch (op){
			case '+':
				result = num1 + num2;
				System.out.println("Result: " + result);
                break;
			
			case '-':
                result = num1 - num2;
                System.out.println("Result: " + result);
                break;

            case '*':
                result = num1 * num2;
                System.out.println("Result: " + result);
                break;

            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println("Result: " + result);
                } else {
                    System.out.println("Cannot divide by zero!");
                }
                break;

            default:
                System.out.println("Invalid operator!");
		}
		in.close();
	}
}