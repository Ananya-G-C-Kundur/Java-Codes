package com.gqt.javacodes.filehandling;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Cricketer implements Serializable{
	String name;
	String country;
	int runs;
	int wickets;
	int catches;
	
	public Cricketer(String name, String country, int runs, int wickets, int catches)
	{
		super();
		this.name = name;
		this.country = country;
		this.runs = runs;
		this.wickets = wickets;
		this.catches = catches;
	}
	void display()
	{
		System.out.println(name);
		System.out.println(country);
		System.out.println(runs);
		System.out.println(wickets);
		System.out.println(catches);
	}
}
public class FileProgram5 {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		// TODO Auto-generated method stub
		
		// Serialization
		
//		String p1 = "C:\\Users\\ANANYA\\OneDrive\\Desktop\\IOOperation\\Cricketer.txt";
//		Cricketer c1 = new Cricketer("MSD", "INDIA", 20000, 30, 300);
//		c1.display();
//		
//		FileOutputStream fos = new FileOutputStream(p1);
//		ObjectOutputStream oos = new ObjectOutputStream(fos);
//		oos.writeObject(c1);
		
		// De-Serialization
		String p1 = "C:\\Users\\ANANYA\\OneDrive\\Desktop\\IOOperation\\Cricketer.txt";
		FileInputStream fis = new FileInputStream(p1);
		ObjectInputStream ois = new ObjectInputStream(fis);
		Cricketer c1 = (Cricketer)ois.readObject();
		c1.display();

	}

}
