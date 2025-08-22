package com.vtd;

import java.util.ArrayList;
import java.util.Scanner;

public class MainV2 {
	private static final ArrayList<DogVN> dogsVN = new ArrayList<>();
	private static final ArrayList<DogFrance> dogsFR = new ArrayList<>();
	private static final ArrayList<DogJapan> dogsJP = new ArrayList<>();
	private static final Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.print("Enter dog number: ");
		int n = scanner.nextInt();

		int count = 0;
		while (count < n) {
			addDog();
			count++;
		}

		System.out.println("===================");
		afterAddDog();
	}

	private static void afterAddDog() {
		for (DogVN vn : dogsVN) {
			vn.noise();
		}
		for (DogFrance fr : dogsFR) {
			fr.noise();
		}
		for (DogJapan jp : dogsJP) {
			jp.noise();
		}
	}

	private static void addDog() {
		System.out.println("1. Dog Viet Nam");
		System.out.println("2. Dog France");
		System.out.println("3. Dog Japan");
		System.out.print("Choice dog type: ");
		int choice = scanner.nextInt();

		switch (choice) {
		case 1 -> dogsVN.add(new DogVN());
		case 2 -> dogsFR.add(new DogFrance());
		case 3 -> dogsJP.add(new DogJapan());
		default -> System.out.println("Dog type not found");
		}
	}
}
