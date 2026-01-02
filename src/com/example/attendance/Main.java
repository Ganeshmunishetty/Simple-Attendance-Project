package com.example.attendance;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		ArrayList<Student> students = new ArrayList<>();

		students.add(new Student("Ganesh"));
		students.add(new Student("Sita"));
		students.add(new Student("Ravi"));
		students.add(new Student("Giri"));
		students.add(new Student("Raju"));
		students.add(new Student("Jagu"));

		while (true) {

			System.out.println("\n ========STudent Attendance========");
			System.out.println("1. Mark Attendance");
			System.out.println("2. Show Attendance");
			System.out.println("3. Exit");
			System.out.println("Choose an option");

			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				System.out.println("Enter Student Name : ");
				String name = sc.next();
				boolean found = false;

				for (Student s : students) {
					if (s.name.equalsIgnoreCase(name))
						s.present = true;
					System.out.println(name + " marked present.");
					found = true;
					break;

				}

				if (!found) {
					System.out.println("student not found");
				}
				break;
			case 2:
				System.out.println("\nAttendance List");
				for (Student s : students) {
					System.out.println(s.name + " - " + (s.present ? "present " : "absent"));

				}
				break;
			case 3:
				System.out.println("Exiting.......");
				sc.close();
				System.exit(0);
				break;
			default:
				System.out.println("invaliud choice !!!!!!!!!!");
				break;

			}
		}
	}
}
