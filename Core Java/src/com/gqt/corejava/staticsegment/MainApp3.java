package com.gqt.corejava.staticsegment;
class Program2{
	int a,b,c;
	static int p,q,r;
	
	//non static block
	{
		a=100;
		b=200;
		c=300;
		
	}
	
	//static block
	static {
		p=1;
		q=2;
		r=3;
		
	}
	
	//nonstatic method
	void display1() {
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		
	}
	
	//static method
	static void display3() {
		System.out.println(p);
		System.out.println(q);
		System.out.println(r);
		
	}
} 
public class MainApp3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Program2.display3();
		Program2.p=7000;
		Program2.display3();
		Program2 p2=new Program2();
		p2.display1();
		p2.display3();
	}

}
