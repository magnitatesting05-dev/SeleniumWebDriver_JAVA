package com.qa.coreJava;

public class Test18 {
	public int x;
	public float y;//0.0 by default
	public char z;
	public boolean w; // false by default	
	public String s	;
	public Test18()
	{
		System.out.println("Default Cosntructor called");
		System.out.println("x="+x+" , z="+z +", s= "+s+" ,y="+y+", w= "+w);
	}
	public  Test18(int a)
	{
		x=a;
		z='Q';
		s="hello";
		System.out.println(x + " " + z + " ,s="+s+", y="+y+", w="+w);
	}
	public Test18(String a)
	{
		x=10;
		z='Q';
		s=a;
System.out.println(x + " " + z + " , s="+s+", y="+y+",w="+w);
	}

	public Test18(int a , String b)
	{
		x=a;
		z='Q';
		s=b;
		System.out.println(x+ " " + z + " , s="+s+", y="+y+", w="+w);
	}
	public Test18(String a, int b)
	{
		x=b;
		z='Q';
		s=a;
		System.out.println(x+ " " + z + " ,s="+s+", y="+y+", w="+w);
	}
}






