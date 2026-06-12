package com.gqt.javacodes.filehandling;
import java.io.File;
import java.io.IOException;

public class FileOperations {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String p1 = "C:\\Users\\ANANYA\\OneDrive\\Desktop\\IOOperation\\file1.txt";
		File f1 = new File(p1);
		f1.createNewFile(); //create the file specified in the path;
		System.out.println(f1.exists()); //checks if the file in the specified path is present or not
		System.out.println(f1.canExecute()); //checks if the file is have execute rights or not
		System.out.println(f1.canWrite()); //checks if the file is have Write rights or not
		System.out.println(f1.canRead()); //checks if the file is have read rights or not
		System.out.println(f1.getAbsoluteFile()); //display the file path
		System.out.println(f1.getCanonicalPath()); //display the file path
		System.out.println(f1.getFreeSpace()); //display the space unallocated in bytes
		System.out.println(f1.getName()); //display the file name
		System.out.println(f1.getParent()); //display the root path
		System.out.println(f1.getPath()); //display the file path
		System.out.println(f1.getTotalSpace()); //display the space available in bytes
		System.out.println(f1.getUsableSpace()); //display the usable space
		System.out.println(f1.hashCode()); //display the unique value for the file object
		System.out.println(f1.isAbsolute()); //checks if it is an absolute path
		System.out.println(f1.isDirectory()); //checks if the path points to directory
		System.out.println(f1.isFile()); //checks if the path points to file
		System.out.println(f1.isHidden()); //checks if the path is points to hidden file
		
		File f2 = new File("C:\\Users\\ANANYA\\OneDrive\\Desktop\\IOOperation\\hidden.txt");
		System.out.println(f2.isHidden());
		System.out.println(f1.lastModified()); //last modified value in terms of long
		System.out.println(f1.length()); //prints the total number of the characters in the file
	}

}
