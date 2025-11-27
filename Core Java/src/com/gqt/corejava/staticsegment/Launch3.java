package com.gqt.corejava.staticsegment;
class Dog{
	String name;
	String color;
	String breed;
	int cost;
	
	void run() {
		System.out.println("Dogs runs");
	}
	void eat() {
		System.out.println("Dogs Eats");
	}
}
public class Launch3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog d1=new Dog();
		System.out.println("Name="+d1.name);
		System.out.println("Color="+d1.color);
		System.out.println("Breed="+d1.breed);
		System.out.println("Cost="+d1.cost);
		System.out.println("--------------");
		
		d1.name="Jimmy";
		d1.color="Black";
		d1.breed="pug";
		d1.cost=5000;
		
		System.out.println("Name="+d1.name);
		System.out.println("Color="+d1.color);
		System.out.println("Breed="+d1.breed);
		System.out.println("Cost="+d1.cost);
		System.out.println("--------------");
		d1.run();
		d1.eat();
	}

}
