package com.vtd;

import java.util.ArrayList;
import java.util.Scanner;

public class MainV1 {
	private static final ArrayList<Dog> dogs = new ArrayList<>();
	private static final Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.print("Enter dog number: ");
		int n = scanner.nextInt();

		while (dogs.size() < n) {
			addDog();
		}
		System.out.println("===================");
		afterAddDog();
	}

	private static void afterAddDog() {
		for (Dog dog : dogs) {
			if (dog instanceof DogVN) {
				DogVN dogVN = (DogVN) dog; // Down casting
				dogVN.noise();
				dogVN.sniffingForCriminals();
			} else if (dog instanceof DogFrance) {
				DogFrance dogFrance = (DogFrance) dog; // Down casting
				dogFrance.noise();
				dogFrance.sniffingForCriminals();
			} else if (dog instanceof DogJapan) {
				DogJapan dogJapan = (DogJapan) dog; // Down casting
				dogJapan.noise();
			}
		}
	}

	private static void addDog() {
		System.out.println("1. Dog Viet Nam");
		System.out.println("2. Dog france");
		System.out.println("3. Dog japan");
		System.out.print("Choise dog type: ");
		int choice = scanner.nextInt();

		Dog dog = null;

		switch (choice) {
		case 1 -> dog = new DogVN(); // Up casting
		case 2 -> dog = new DogFrance(); // Up casting
		case 3 -> dog = new DogJapan(); // Up casting
		default -> System.out.println("Dog type not found");
		}

		if (dog != null) {
			dogs.add(dog);
		} else {
			addDog();
		}
	}
}
