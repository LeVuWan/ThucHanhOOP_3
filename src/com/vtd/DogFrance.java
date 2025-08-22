package com.vtd;

public class DogFrance extends Dog implements Hound {
	public DogFrance() {
		super();
	}

	@Override
	public void sniffingForCriminals() {
		System.out.println("Sniffing for criminals");
	}

	@Override
	public void eat(Bone bone) {
		System.out.println("Run to eat bone");
	}

	@Override
	public void noise() {
		System.out.println("Ghê ghê");
	};

	public void eat(Pate pate) {
		System.out.println("Eating pate");
	}
}
