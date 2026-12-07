package edu.monmouth.shape;

import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Lab2 {

	public static void main(String[] args) {
		// verify 1 cmd line arg is present
		if (args.length != 1) {
			System.err.println("Use the Lab2 output file: Lab2Output.txt");
			System.exit(-1);
		}

		// redirect stdout & stderr to smd line arg
		try {
			PrintStream output = new PrintStream(args[0]);
			System.setOut(output);
			System.setErr(output);
		} catch (FileNotFoundException e) {
			System.err.println("Cannot open " + args[0] + " " + e);
			System.exit(-1);
		}

		Circle c1 = new Circle("c1", 100);
		Circle c2 = new Circle("c2", 2);
		Circle c3 = new Circle("c3", 30);
		Circle c4 = new Circle("c4", 408);
		Circle c5 = new Circle("c5", 5);
		Circle c6 = new Circle("c3", 5);
		Circle c7 = new Circle("c4", 8);
		Rectangle r1 = new Rectangle("r1", 10, 12);
		Rectangle r3 = new Rectangle("r3", 3, 3);
		Rectangle r4 = new Rectangle("r4", 4, 32);
		Rectangle r5 = new Rectangle("r5", 5, 1);
		Rectangle r0 = new Rectangle("r0", 10, 12);
		Rectangle r2 = new Rectangle("r2", 2, 20);

		// create List that houses Circle objects
		List<Circle> circleList = new ArrayList<Circle>();
		// insert Circle objects into List
		circleList.add(c1);
		circleList.add(c2);
		circleList.add(c3);
		circleList.add(c4);
		circleList.add(c5);
		circleList.add(c6);
		circleList.add(c7);
		// iterate thru List 3 ways
		System.out.println("Circle List using enhanced for loop:");
		for (Circle circle : circleList) {
			System.out.println(circle);
		}
		System.out.println("Circle List using Iterator:");
		Iterator<Circle> circleIterator = circleList.iterator();
		while (circleIterator.hasNext()) {
			System.out.println(circleIterator.next());
		}
		System.out.println("Circle List using size() and get():");
		for (int i = 0; i < circleList.size(); i++) {
			System.out.println(circleList.get(i));
		}
		// sort List
		Collections.sort(circleList);
		// iterate thru List verifying Circle objects are in ascending order
		System.out.println("Circle List after sorting:");
		boolean circlesAscending = true;
		for (int i = 0; i < circleList.size(); i++) {
			System.out.println(circleList.get(i));
			if (i > 0 && circleList.get(i - 1).compareTo(circleList.get(i)) > 0) {
				circlesAscending = false;
			}
		}
		System.out.println("Circle List is in ascending order: " + circlesAscending);


		// create List that houses Rectangle objects
		List<Rectangle> rectangleList = new ArrayList<Rectangle>();
		// insert Rectangle objects into List
		rectangleList.add(r1);
		rectangleList.add(r3);
		rectangleList.add(r4);
		rectangleList.add(r5);
		rectangleList.add(r0);
		rectangleList.add(r2);
		// iterate thru List 3 ways
		System.out.println("Rectangle List using enhanced for loop:");
		for (Rectangle rectangle : rectangleList) {
			System.out.println(rectangle);
		}
		System.out.println("Rectangle List using Iterator:");
		Iterator<Rectangle> rectangleIterator = rectangleList.iterator();
		while (rectangleIterator.hasNext()) {
			System.out.println(rectangleIterator.next());
		}
		System.out.println("Rectangle List using size() and get():");
		for (int i = 0; i < rectangleList.size(); i++) {
			System.out.println(rectangleList.get(i));
		}
		// sort List
		Collections.sort(rectangleList);
		// iterate thru List verifying Rectangle objects are in ascending order
		System.out.println("Rectangle List after sorting:");
		boolean rectanglesAscending = true;
		for (int i = 0; i < rectangleList.size(); i++) {
			System.out.println(rectangleList.get(i));
			if (i > 0 && rectangleList.get(i - 1).compareTo(rectangleList.get(i)) > 0) {
				rectanglesAscending = false;
			}
		}
		System.out.println("Rectangle List is in ascending order: " + rectanglesAscending);

		Circle findThisCircle = new Circle("cx", 98);
		Rectangle findThisRectangle = new Rectangle("r4", 4, 4);

		// using binary search algo, search their respective Lists
		int circleIndex = Collections.binarySearch(circleList, findThisCircle);
		int rectangleIndex = Collections.binarySearch(rectangleList, findThisRectangle);
		// print out if they are found
		if (circleIndex >= 0) {
			System.out.println(findThisCircle + " found at index " + circleIndex);
		} 
		else {
			System.out.println(findThisCircle + " not found");
		}
		
		if (rectangleIndex >= 0) {
			System.out.println(findThisRectangle + " found at index " + rectangleIndex);
		} 
		else {
			System.out.println(findThisRectangle + " not found");
		}
	}

}
