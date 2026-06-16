package com.gqt;

import javax.swing.*;
import java.io.*;

public class ResumeSummary extends JFrame {

	JTextArea ta;
	JButton btn;

	public ResumeSummary() {

		setTitle("Resume Summary");
		setSize(800, 600);
		setLayout(null);

		btn = new JButton("Display Summary");
		btn.setBounds(300, 20, 180, 30);

		ta = new JTextArea();
		ta.setEditable(false);

		JScrollPane sp = new JScrollPane(ta);
		sp.setBounds(20, 70, 740, 450);

		add(btn);
		add(sp);

		btn.addActionListener(e -> displaySummary());

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
	}

	public void displaySummary() {

		String path = "C:\\File Handling\\resume.txt";

		try {

			BufferedReader br = new BufferedReader(new FileReader(path));

			String line;

			ta.setText("");

			ta.append("====================================\n");
			ta.append("          RESUME SUMMARY\n");
			ta.append("====================================\n\n");

			// Name
			line = br.readLine();
			ta.append("Name : " + line + "\n\n");

			// Contact
			line = br.readLine();
			ta.append("Contact : " + line + "\n\n");

			while ((line = br.readLine()) != null) {

				if (line.equalsIgnoreCase("Education")) {

					ta.append("\nEDUCATION:\n");

					br.readLine(); // Skip heading row

					ta.append(br.readLine() + "\n");
				}

				else if (line.equalsIgnoreCase("Work Experience")) {

					ta.append("\nEXPERIENCE:\n");

					ta.append(br.readLine() + "\n");
				}

				else if (line.equalsIgnoreCase("Projects")) {

					ta.append("\nPROJECTS:\n");

					ta.append("- " + br.readLine() + "\n");

					// Skip project details
					while ((line = br.readLine()) != null &&
						   !line.equalsIgnoreCase("Technical Skills")) {

						if (line.contains("Sentiment Analysis")) {
							ta.append("- " + line + "\n");
						}
					}

					ta.append("\nSKILLS:\n");
				}

				if (line != null && line.equalsIgnoreCase("Technical Skills")) {

					while ((line = br.readLine()) != null &&
						   !line.equalsIgnoreCase("Certifications")) {

						if (line.contains(":")) {
							ta.append(line + "\n");
						}
					}

					ta.append("\nCERTIFICATIONS:\n");

					while ((line = br.readLine()) != null) {
						ta.append(line + "\n");
					}
				}
			}

			br.close();

		}
		catch (Exception e) {
			ta.setText("Error Reading File\n" + e.getMessage());
		}
	}

	public static void main(String[] args) {
		new ResumeSummary();
	}
}