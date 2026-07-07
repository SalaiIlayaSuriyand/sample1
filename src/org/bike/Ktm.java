package org.bike;


public class Ktm extends Bike{
	public void cost(int cost) {
		System.out.println("Cost of the bike: " +cost);
	}
	public void speed(String speed) {
		System.out.println("Speed of the bike: " +speed);
	}
public static void main(String[] args) {
	Ktm k =new Ktm();
	k.cost(400000);
	k.speed("350kmph");
	k.cost(300000);
	k.speed("220kmph");
}	
}
