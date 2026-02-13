package com.student.main;

import java.util.Scanner;

import com.studentapp.model.Person;
import com.studentapp.model.Student;
import com.studentapp.util.Validator;

public class MainApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Validator v = new Validator();
		while (true) {
			System.out.println("\n===== STUDENT MANAGEMENT MENU =====");
			System.out.println("1. Add Student");
			System.out.println("2. Show Total Students");
			System.out.println("3. Exit");
			System.out.print("Enter choice: ");
			int choice = sc.nextInt();

			if (choice == 3) {
				System.out.println("Exiting program");
				break;
			}

			switch (choice) {
			case 1:
				System.out.println("Enetr stiudent id: ");
				int id = sc.nextInt();

				System.out.print("Enter Name: ");
				String name = sc.next();

				int[] marks = new int[5];
				for (int i = 0; i < 5; i++) {
					System.out.println("Enter Mark " + (i + 1) + ": ");
					int m = sc.nextInt();

					if (m < 0) {
						System.out.println("Negative mark ignored(contineu)");
						i--;
						continue;
					}
					marks[i] = m;
				}

				System.out.println("Enter Gender(m/f): ");
				char gender = sc.next().charAt(0);

				System.out.println("Enter college Name: ");
				String college = sc.next();

				Student st = new Student(id, name, marks, gender, college);

				double avg = st.calculateAverage(marks);

				int gradeLevel = (int) avg;

				System.out.println("\nAverage Marks: " + avg);
				System.out.println("Grade Level (int cast): " + gradeLevel);
				
				if (st.isEligible(avg)) {
				    System.out.println("Scholarship Status: Eligible ✔");
				} else {
				    System.out.println("Scholarship Status: Not Eligible ✘");
				}

				// If / Else-if
				if (avg > 90)
					System.out.println("Performance: Excellent");
				else if (avg > 75)
					System.out.println("Performance: Good");
				else
					System.out.println("Performance: Needs Improvement");

				// Nested If (Girls scholarship)
				if (gender == 'F') {
					boolean allAbove85 = true;
					for (int m : marks) {
						if (m <= 85) {
							allAbove85 = false;
							break;
						}
					}

					if (allAbove85) {
						System.out.println("Eligible for Girls Scholarship");
					}
				}

				// Switch grade
				switch (gradeLevel / 10) {
				case 10:
				case 9:
					System.out.println("Grade: A");
					break;
				case 8:
					System.out.println("Grade: B");
					break;
				case 7:
					System.out.println("Grade: C");
					break;
				default:
					System.out.println("Grade: D");
				}

				// Polymorphism
				Student p = new Student(id, name);
				// p.displayInfo();

				st.ShowWelcome();
				break;

			case 2:
				Student.showToatlStudent();
				break;

			default:
				System.out.println("Invalid option!");
			}

			// Do-while confirmation
			String ans;
			do {
				System.out.print("Do you want to continue? (yes/no): ");
				ans = sc.next();
			} while (!ans.equalsIgnoreCase("yes") && !ans.equalsIgnoreCase("no"));

			if (ans.equalsIgnoreCase("no")) {
				break;
			}
		}

	}

}
