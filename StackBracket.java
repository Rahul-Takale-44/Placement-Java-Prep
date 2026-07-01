
import java.util.ArrayList;

public class StackBracket{
	public static void main(String[] args)
	{
		String s = "55*64*45";
		
//		[2,5,5,6]
//		[*,*,*]
//				
//				
//				
//				[10,5,6]
//				[*,*]
//						
//						[50 , 6]
//						[*]
//								
//								[300]
//								[]
										
										
						
				
				
				
		ArrayList<Integer> digit = new ArrayList<>();
		ArrayList<Character> operator = new ArrayList<>();
		int num = 0;
		for(int i=0;i<s.length();i++)
		{
			char ch = s.charAt(i);
			if (Character.isDigit(ch))
				num = num*10 + (ch - '0');
			else
			{
				digit.add(num);
				operator.add(ch);
				num = 0;
			}
		}
		digit.add(num);
		
		System.out.println(digit);
		System.out.println(operator);
		
		for(int i = 0; i<operator.size();)
		{
			char ch = operator.get(i);
			if(ch == '*' || ch == '/')
			{
				int val1 = digit.get(i);
				int val2 = digit.get(i+1);
				
				int res = (ch=='*')? val1*val2 : val1/val2;
				digit.set(i, res);
				digit.remove(i+1);
				operator.remove(i);
			}
			
			else
				i++;
		}
		
		for(int i = 0; i<operator.size();)
		{
			char ch = operator.get(i);
			
			if(ch == '+' || ch == '-')
			{
				int val1 = digit.get(i);
				int val2 = digit.get(i+1);
				
				int res = (ch=='+')? val1+val2 : val1-val2;
				digit.set(i, res);
				digit.remove(i+1);
				operator.remove(i);
			}
			
			else
				i++;
		}
		System.out.println(digit);
	}

}