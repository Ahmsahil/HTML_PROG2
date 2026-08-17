package week2;
import java.io.IOException;
import java.io.FileWriter; 
import java.io.File; 
import java.util.Scanner; 


public class File_ConFig {
	public static void main(String[]args) throws IOException {
		
		//This file only writes to the File like Test.txt
		FileWriter w = new FileWriter("Test.txt"); 
		w.write("lets see of this will be writen to the list \n"); 
		w.write("see if this works\n");
		w.write("see you soon"); 
		w.close();
		
		
		//To read file we do this 
		File f  = new File("Test.txt");
		Scanner s = new Scanner(f);
			while(s.hasNextLine()) {
				String l = s.nextLine(); 
				System.out.println(l); 
				}
			s.close(); 
		
		//To open a file you do this 
		File f = new File("Test.txt"); 
		Scanner s = new Scanner(f); 
		
		//To close a file you do this 
		FileWriter w = new FileWriter("Test.txt"); 
		s.close(); 
		
		// To read from the keyboard
		Scanner s = new Scanner(System.in); 
	    
		// To get information about the file
		File f = new File("Test.txt"); 
		
		// To add to an exixting file 
		FileWriter w = new FileWriter("Test.txt", true);
		
		// To check if a file exists 
		File f  = new File("Text.txt"); 
		if(f.exists()) {
			System.out.println("File exists!"); 	
		}else {
			System.out.println("File does not exit"); 
		}
	
	}
}
