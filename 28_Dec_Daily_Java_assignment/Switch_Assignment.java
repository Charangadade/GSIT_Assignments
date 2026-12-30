package day2;

public class Switch_Assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num1=20,num2=6;
		char symbol='%';
		
		switch(symbol)
		{
		case '+': System.out.println(num1+num2);
		break;
		case '-': System.out.println(num1-num2);
		break;
		case '*': System.out.println(num1*num2);
		break;
		case '/': System.out.println(num1/num2);
		break;
		case '%': System.out.println(num1%num2);
		break;
		}
	}

}
