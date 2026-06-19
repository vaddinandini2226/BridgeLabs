package strings;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Scanner;

public class Strings1 {
	public static char firstNonReapeatingChar(String s)
	{
		HashMap<Character, Integer> hm=new HashMap<Character,Integer>();
		for(Character c:s.toCharArray())
		{
			hm.put(c,hm.getOrDefault(c, 0)+1);
		}
		for(Entry<Character,Integer> entry:hm.entrySet())
		{
			if(entry.getValue()==1)
			{
				return entry.getKey();
			}
		}
		return ' ';
	}
	public static void nonRepeatingCharacter(String s)
	{
		for(int i=0;i<s.length();i++)
		{	char c1=s.charAt(i);
			int count=0;
			for(int j=0;j<s.length();j++)
			{
				char c2=s.charAt(j);
				if(c1==c2)
				{
					count++;
				}
			}
			if(s.indexOf(s.charAt(i))==i)
			{
				System.out.println(c1+" : "+count);
				break;
			}
		}
	}
	public static void  removeDuplicates(String s)
	{
		String temp="";
		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if(temp.indexOf(c)==-1)
			{
				temp=temp+c;
			}
		}
		System.out.println(temp);
	}
	public static void  Duplicates(String s)
	{
		String temp="";
		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if(temp.indexOf(c)==-1)
			{
				temp=temp+c;
			}
			else
			{
				System.out.println(c);
			}
		}
//		System.out.println(temp);
	}
	public static void longestSubstring(String s)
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
			if(temp.length()>=res.length())
			{
				res=temp;
			}
		}
		System.out.println(res.length()+" "+res);
	}
	public static boolean rotations(String s,String s1)
	{
		 return s.concat(s).contains(s1);
	}
//	public static String  longestCommonPrefix(String[] s)
//	{
//		if(s==null ||s.length==0)
//		{
//			return "";
//		}
//		
//		for(int i=0;i<s[0].length();i++)
//		{
//			char c=s[0].charAt(i);
//			for(int j=0;j<s.length;j++)
//			{
//				if(i>s[j].length()||c!=s[j].charAt(i))
//				{
//					return s.substring(0,i);
//				}
//			}
//		}
//	}
//	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String s1=sc.nextLine();
//		System.out.println(firstNonReapeatingChar(s));
//		System.out.println(nonRepeatingCharacter(s));
//		nonRepeatingCharacter(s);
//		removeDuplicates(s);
//		Duplicates(s);
//		longestSubstring(s);
		System.out.println(rotations(s, s1));
		sc.close();
		

	}

}
