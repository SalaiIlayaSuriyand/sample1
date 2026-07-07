package org.bike;

public class Bike {
	
	public void cost(int cost) {
		System.out.println("Cost of the bike: " +cost);
	}
	public void speed(String speed) {
		System.out.println("Speed of the bike: " +speed);
	}
	
	public void costBike() {
		

	}
	
	public void bikeModel() {
		

	}
	
public static void main(String[] args) {
	Bike b = new Bike();
	b.cost(300000);
	b.speed("220kmph");
}	
}
