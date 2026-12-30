package day2;

public class Factors_While {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=12,inc=1;
		while(inc<=num)
		{
			if(num%inc==0)
			{
				if(num==inc)
				{
		      System.out.print(inc);
				}
				else
					System.out.print(inc+",");
			}
			inc++;
		}

	}

}
