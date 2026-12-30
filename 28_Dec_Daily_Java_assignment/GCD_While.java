package day2;

public class GCD_While {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1=24,num2=36,min=0,i=1, gcd=1;
		if(num1<num2)
		{
			min=num1;
		}
		else
		{
			min=num2;
		}
		while(i<=min)
		{
			if(num1%i==0 && num2%i==0)
			{
				gcd=i;
					}
			i++;
			
		}
		System.out.println(gcd);	

				

	}

}
