package com.gqt.javacodes.filehandling;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileOperations1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			String p1 = "C:\\Users\\ANANYA\\OneDrive\\Desktop\\IOOperation\\file2.txt";
			FileWriter fw = new FileWriter(p1);
			fw.write("Hello Welcome back to my Channel");
			fw.close();
			
			System.out.println("Reading the data from the file :");
			FileReader fr = new FileReader(p1);
			Scanner sc = new Scanner(fr);
			while (sc.hasNextLine())
			{
				String temp = sc.next();
				System.out.println(temp);
			}
			sc.close();
			fr.close();
		}
		catch (IOException e) {
			// TODO: handle exception
			e.printStackTrace();
		}

	}

}
