package day2;

public class Factorial_While {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=7,inc=1,fact=1;
		while(inc<=num)
		{
			if(inc==num)
			{
				System.out.print(inc);
				fact*=inc;
				inc++;
			}
			else
			{
				System.out.print(inc+"*");
			fact*=inc;
			inc++;
			}							
			
		}
		System.out.println(" = "+fact);
		

	}

}
