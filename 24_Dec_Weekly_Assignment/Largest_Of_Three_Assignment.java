package day2;

public class Largest_Of_Three_Assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num1=25,num2=48,num3=36;
		if(num1>num2)
		{
			if(num1>num3)
			{
				System.out.println("Largest number: "+num1);
			}
			else
				System.out.println("Largest number: "+num3);
		}
		else
		{
			if(num2>num3)
			{
				System.out.println("Largest number: "+num2);
			}
			else
				System.out.println("Largest number: "+num3);
		}
			

	}

}
