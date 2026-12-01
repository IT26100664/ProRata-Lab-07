import java.util.Scanner;
public class IT26100664Lab7Q3{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		//variable assing
		float amount;
		double discount;
		char mode;
		
		//this loop for get input for customer
		for(int i =1;i<=5;i++){
			System.out.println("coustomer "+i);
			System.out.print("Enret total bill amount: ");
			amount=input.nextInt();
			System.out.print("Enter the mode of payment cash (C or c) or other (O or o): ");
			mode=input.next().charAt(0);
			
			//chek the letter & payment validation & calculation
			switch(mode){
				case 'C' :	discount=amount*5.0/100.0;
							System.out.println("Discount is: "+discount);
							System.out.println("Amount to be paid: "+(amount-discount));
							break;
							
				case 'c' :  discount=amount*5.0/100.0;
							System.out.println("Discount is: "+discount);
							System.out.println("Amount to be paid: "+(amount-discount));
							break;
							
				case 'O' :  System.out.println("No discount applicable");
							System.out.println("Amount to be paid: "+ amount);
							break;			
				
				case 'o' :  System.out.println("No discount applicable");
							System.out.println("Amount to be paid: "+ amount);
							break;	
							
				default  :	System.out.println("payment mode is not valid");		
				
			}
			System.out.println();
		}
	}
}