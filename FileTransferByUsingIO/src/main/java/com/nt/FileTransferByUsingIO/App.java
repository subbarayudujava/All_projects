package com.nt.FileTransferByUsingIO;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Scanner;

public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {

			System.out.println("Enter the Sorurce file");
			String str = sc.nextLine();
			FileInputStream fis = new FileInputStream(str);
			System.out.println("Enter the Destination file");
			String dstr = sc.nextLine();
			FileOutputStream fos = new FileOutputStream(dstr);
			int a;
			while ((a = fis.read()) != -1) {
				fos.write(a);
			}
			System.out.println("Succufully copied on to the file");
			fis.close();
			fos.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
