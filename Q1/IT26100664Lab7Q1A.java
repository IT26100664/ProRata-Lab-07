import java.util.Scanner;
public class  IT26100664Lab7Q1A{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		//declare the variable
		int number[] = new int[4];
		int i=0,total=0;
		double avg=0;
		String result;
		
		//user input
		for(i=0;i<number.length;i++){
			System.out.print("enter your mark " + (i+1)+ " : ");
			int mark = input.nextInt();
			
			//chek validation & save the mark in [i]
			if(mark<=100 && mark>=0){
			number[i]=mark;
			total=total+number[i];
			}
			else{//invalid & exit 
				System.out.print("wrong marks");
				System.exit(0);
				
			}
		}
		//calculate total & average
		avg=total/number.length;
		System.out.println("");
		System.out.println("average is : "+avg);
		
		//chek grade
		if(avg>=75){
			System.out.print("Overall Grade is : distinction");
		}
		else if(avg>=50){
			System.out.print("Overall Grade is : credit");
		}
		else{
			System.out.print("Overall Grade is : Fail");
		}
		
	}
}
 