package com.gqt.javacodes.filehandling;
import java.io.FileWriter;
import java.io.IOException;

public class FileOperations2 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String p1 = "C:\\Users\\ANANYA\\OneDrive\\Desktop\\IOOperation\\file2.txt";
		FileWriter fw = new FileWriter(p1);
		fw.write("Hello Welcome back to my Channel");
		
		fw.close();
	}

}
