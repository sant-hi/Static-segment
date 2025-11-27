package com.gqt.corejava.staticsegment;
class Program1{
	int a,b,c;
	static int p,q,r;
	
	//non static block
	{
		a=100;
		b=200;
		c=300;
		p=9;
		q=8;
		r=7;
	}
	
	//static block
	static {
		p=1;
		q=2;
		r=3;
		a=8;
		b=7;
		c=6;
	}
	
	//nonstatic method
	void display1() {
		System.out.println("a");
		System.out.println("b");
		System.out.println("c");
		System.out.println("p");
		System.out.println("q");
		System.out.println("r");
	}
	
	//static method
	static void display2() {
		System.out.println("p");
		System.out.println("q");
		System.out.println("r");
		System.out.println("a");
		System.out.println("b");
		System.out.println("c");
	}
}
public class MainApp2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Program1.display2();
		Program1.p=7000;
		Program1.display2();
		Program1 p1=new Program1();
		p1.display1();
		p1.display2();
		
	}

}
