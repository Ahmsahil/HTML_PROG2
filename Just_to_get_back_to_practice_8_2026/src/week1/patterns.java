package week1;
import java.util.Scanner; 


public class patterns {
	public static void main(String[]args) {
	patterns patterns = new patterns();
	
			
        patterns.Read_UP_TO(); 	
	    patterns.flip(); 
	    patterns.Make_triangle(); 
	    patterns.copy(); 
	}
	
	
	//This function reads the number you give it so up too! 
	void Read_UP_TO() {
		Scanner s = new Scanner(System.in); 
		 System.out.println("please enter a number"); 
	    	int num = s.nextInt();  
	 	      for (int i =0; i < num +1; i++){
	 		         System.out.println(i); 
	 	            }
	          }
	
	// This function only reverses the numbers that is given by scanner!
	void flip() {
	   Scanner s1 = new Scanner(System.in); 
	   		System.out.println("Enter a 5 digite number to switch"); 
	   		 int flip = s1.nextInt();
	   		 int reverse =0; 
	   		   for (int i = flip; i>0; i /=10) {
	   			   reverse = reverse * 10 + i % 10;  
	   		   }
		System.out.println(reverse); 
	}
	
	// This function only creates a triangle with the number it gets by scanner!
	void Make_triangle() {
		Scanner s2 = new Scanner(System.in); 
			System.out.println("Enter a number to make a trinagle out of it for you"); 
			int Trig = s2.nextInt(); 
			
			for(int i = 0; i <= Trig;i++) { 
				for (int j = 1; j <=i; j++){
					System.out.print(Trig);
				}
				System.out.println(); 
				}
	       }
	
	// simply repeats the number you give it!
	void copy() {
		Scanner s3 = new Scanner(System.in); 
			System.out.println("enter a number to get it's copy"); 
			int cpy = s3.nextInt(); 
			System.out.println(cpy +"" + cpy); 
	}
	
	
	
	
}
