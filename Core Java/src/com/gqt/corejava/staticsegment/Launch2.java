package com.gqt.corejava.staticsegment;
class Dog{
	String name;
	String color;
	String breed;
	int cost;
	
	void allocateData() {
		name="Rockey";
		color="Black";
		breed="gs";
		cost=7000;
	}
	void display() {
		System.out.println(name);
		System.out.println(color);
		System.out.println(breed);
		System.out.println(cost);
	}
}
public class Launch2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog d1=new Dog();
		d1.name="Sammy";
		d1.allocateData();
		d1.display();
		
	}

}
