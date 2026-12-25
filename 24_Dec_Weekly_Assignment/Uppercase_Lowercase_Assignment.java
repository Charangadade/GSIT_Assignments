package day2;

public class Uppercase_Lowercase_Assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		char casechar = 'G';
		if((int)casechar >= 65)
		{
			if((int)casechar <= 90)
				System.out.println(casechar+" is an uppercase letter.");
			if((int)casechar >= 97)
			{
				if((int)casechar <= 122)
					System.out.println(casechar+" is an lowercase letter.");		
		}
		
		}
		else
			System.out.println(casechar+" is not an alphabet");
	}

}
