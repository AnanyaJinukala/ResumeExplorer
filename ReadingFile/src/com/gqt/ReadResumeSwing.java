package com.gqt;


import javax.swing.*;
import java.awt.event.*;
import java.io.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class ReadResumeSwing extends JFrame {

	JTextArea ta;
	JButton btn;

	public ReadResumeSwing() {

		setTitle("Resume Information Management System");
		setSize(800, 600);
		setLayout(null);

		btn = new JButton("Display Resume");
		btn.setBounds(300, 20, 180, 30);

		ta = new JTextArea();
		ta.setEditable(false);

		JScrollPane sp = new JScrollPane(ta);
		sp.setBounds(20, 70, 740, 450);

		add(btn);
		add(sp);

		btn.addActionListener(e -> displayResume());

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
	}

	public void displayResume() {

		String p1 = "C:\\File Handling\\resume.txt";

		try {

			FileReader fr = new FileReader(p1);
			BufferedReader br = new BufferedReader(fr);

			String line;

			ta.setText("");
			ta.append("========================================\n");
			ta.append("          RESUME DETAILS\n");
			ta.append("========================================\n\n");

			while ((line = br.readLine()) != null) {

				if (line.equalsIgnoreCase("Education")
						|| line.equalsIgnoreCase("Work Experience")
						|| line.equalsIgnoreCase("Projects")
						|| line.equalsIgnoreCase("Technical Skills")
						|| line.equalsIgnoreCase("Certifications")) {

					ta.append("\n----------------------------------------\n");
					ta.append(line.toUpperCase() + "\n");
					ta.append("----------------------------------------\n");
				}
				else {
					ta.append(line + "\n");
				}
			}

			ta.append("\n========================================");
			ta.append("\n          END OF RESUME");
			ta.append("\n========================================");

			br.close();
			fr.close();

		}
		catch (IOException e) {
			ta.setText("Error Reading File");
		}
	}

	public static void main(String[] args) {
		new ReadResumeSwing();
	}
}

