package datatypes;

import java.util.Scanner;

public class WrapperExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the byte data:");
		Byte b=new Byte( sc.nextByte());
		System.out.println("Byte data="+b);
		System.out.println("---------------");
		System.out.println("Enter the short data:");
		Short s=new Short (sc.nextShort());
		System.out.println("Short data="+s);
		System.out.println("---------------");
		System.out.println("Enter the int data:");
		Integer i=new Integer (sc.nextInt());
		System.out.println("Int data="+i);
		System.out.println("---------------");
		System.out.println("Enter the long data:");
		Long l=new Long(sc.nextLong());
		System.out.println("Long data="+l);
		System.out.println("---------------");
		System.out.println("Enter the float data:");
		Float f=new Float(sc.nextFloat());
		System.out.println("Float data="+f);
		System.out.println("---------------");
		System.out.println("Enter the double data:");
		Double d=new Double(sc.nextDouble());
		System.out.println("Double data="+d);
		System.out.println("---------------");
		System.out.println("Enter the string:");
		String str=new String(sc.nextLine());
		System.out.println("String data="+str);
		System.out.println("---------------");
		Character c=new Character('a');
		System.out.println("Character data="+c);
		System.out.println("---------------");
		Boolean b1=new Boolean(true);
		System.out.println("Boolean data="+b1);
		sc.close();
	}

}
