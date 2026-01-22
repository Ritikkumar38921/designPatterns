package com.act21.hyperform3.designPattern;

abstract class Beverage {

	protected String name;

	final void prepare() {

		boilWater();
		intermediateProcess();
		putInCup();
	}

	void boilWater() {
		System.out.println("Boiling Water...");
	}

	void putInCup() {
		System.out.println("Put in cup");
	}

	abstract void intermediateProcess();

}

class TeaBeverage extends Beverage {

	public TeaBeverage(String name) {
		this.name = name;
	}

	@Override
	void intermediateProcess() {
		System.out.println("Tea Intermediate Process");
	}

}

class CoffeeBeverage extends Beverage {

	public CoffeeBeverage(String name) {
		this.name = name;
	}

	@Override
	void intermediateProcess() {
		System.out.println("Coffee Intermediate Process");
	}

}

public class TemplateDesignPattern {

	public static void main(String[] args) {

		TeaBeverage teaBeverage = new TeaBeverage("TEA");
		CoffeeBeverage coffeeBeverage = new CoffeeBeverage("COFFEE");

		teaBeverage.prepare();
		coffeeBeverage.prepare();

	}

}
