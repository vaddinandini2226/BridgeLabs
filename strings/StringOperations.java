package strings;

import java.util.Scanner;

public class StringOperations {
	static void firstNonRepeating(String s)
	{
		for(int i=0;i<s.length();i++)
		{
			int count=0;
			
			for(int j=0;j<s.length();j++)
			{
				if(s.charAt(i)==s.charAt(j))
				{
					count++;
				}
			}
			if(s.indexOf(s.charAt(i))==i)
			{
				System.out.println(s.charAt(i)+" : "+count);
			}
//			if(count==1)
//			{
//				System.out.println(s.charAt(i));
//				break;
//			}
		}
	}
	static String reverse(String s)
	{
		String rev="";
		for(int i=s.length()-1;i>=0;i--)
		{
			rev=rev+s.charAt(i);
		}
		return rev;
	}
	static void reverseWord(String s)
	{
		String[] ar=s.split(" ");
		for(int i=0;i<ar.length;i++)
		{
			System.out.print(reverse(ar[i]+" "));
		}
	}
	static void longestSubString(String s)
	{
		String res="";
		for(int i=0;i<s.length();i++)
		{
			String temp="";
			for(int j=i;j<s.length();j++)
			{
				if(temp.indexOf(s.charAt(j))==-1)
				{
					temp=temp+s.charAt(j);
				}
				else
				{
					break;
				}
			}
			if(temp.length()>res.length())
			{
				res=temp;
			}
		}
		System.out.println(res+" "+res.length());
	}
	static void prefix(String[] s)
	{
//		String first=s[0];
		for(int i=0;i<s[0].length();i++)
		{	char c=s[0].charAt(i);
			for(int j=0;j<s.length;j++)
			{
				if(i>=s[j].length()&&c!=s[j].charAt(i))
				{
					System.out.println(s[0].substring(0,i));
					return;
				}
			}
		}
	}
	static void toggleCase(String s)
	{	String res="";
		for(int i=0;i<s.length();i++)
		{	char c=s.charAt(i);
			if(c>=65 && c<=90)
			{
				res=res+(char)(c+32);
			}
			else
			{
				res=res+(char)(c-32);
			}
		}
		System.out.println(res);
	}
	static boolean isDigit(String s)
	{
		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if(c<48 || c>57)
			{
				return false;
			}
		}
		return true;
	}
	static void removeSpecialCharacters(String s)
	{
		String rev="";
		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if((c>='a' && c<='z')||(c>='A' && c<='Z'))
			{
				rev=rev+c;
			}
		}
		System.out.println(rev);
	}
	static void longestWord(String[] s)
	{	String max=s[0];
		for(int i=0;i<s.length;i++)	
		{
			if(s[i].length()>max.length())
			{
				max=s[i];
			}
		}
		System.out.println(max);
	}
	static void stringCompression(String s)
	{
//		String res="";
//		System.out.println("hello");
		int i=0,j=0,count=0;
		while( j<s.length())
		{
			if(s.charAt(i)==s.charAt(j))
			{
				count++;
				j++;
				
			}
			else
			{
				System.out.print(s.charAt(i)+" "+count);
				count=0;
				i=j;
			}
		}
		System.out.println(s.charAt(i)+" "+count);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine(); 
//		String[] ar={"flower","flight","fly"};
//		firstNonRepeating(s);
//		reverseWord(s);
//		longestSubString(s);
//		prefix(ar);
//		toggleCase(s);
//		System.out.println(isDigit(s));
//		removeSpecialCharacters(s);
//		longestSubString(s);
//		String []s= {"java","spring","boot","microservices"};
//		longestWord(s);
		stringCompression(s);
		sc.close();
		
	}

}
