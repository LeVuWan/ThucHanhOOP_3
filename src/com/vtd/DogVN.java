package com.vtd;

public class DogVN extends Dog implements Hound {

	public DogVN() {
		super();
	}

	@Override
	public void sniffingForCriminals() {
		System.out.println("Sniffing for criminals");
	}

	@Override
	public void noise() {
		System.out.println("Gau gau");
	}

	@Override
	public void eat(Bone bone) {
		System.out.println("Run to eat bone");
	};

	public void eat(Shit shit) {
		System.out.println("Eating shit......");
	}

}
