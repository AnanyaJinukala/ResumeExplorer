package com.gqt;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class ReadResume {
	public static void main(String[] args) throws IOException {

		String p1 = "C:\\File Handling\\resume.txt";

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Section Name:");
//		System.out.println("Education");
//		System.out.println("Work Experience");
//		System.out.println("Projects");
//		System.out.println("Technical Skills");
//		System.out.println("Certifications");

		String section = sc.nextLine();

		FileReader fr = new FileReader(p1);
		BufferedReader br = new BufferedReader(fr);

		String line;
		boolean print = false;

		while ((line = br.readLine()) != null) {

			if (line.equalsIgnoreCase(section)) {
				print = true;
				System.out.println("\n" + line);
				continue;
			}

			if (print) {

				if (line.equals("Education")
						|| line.equals("Work Experience")
						|| line.equals("Projects")
						|| line.equals("Technical Skills")
						|| line.equals("Certifications")) {

					break;
				}

				System.out.println(line);
			}
		}

		br.close();
		fr.close();
		sc.close();
	}
}
