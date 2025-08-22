package com.vtd;

public class DogJapan extends Dog {
	public DogJapan() {
		super();
	}

	@Override
	public void noise() {
		System.out.println("Hây Hây");
	}

	@Override
	public void eat(Bone bone) {
		System.out.println("Run to eat bone");
	};
}
