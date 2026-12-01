import java.util.Scanner;
public class  IT26100664Lab7Q1B{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		//2D array
		int number[][]=new int[3][4];
		int i,j;
		
		for(i=0;i<3;i++){
			int total=0;
		    double average=0.0;
			System.out.println("Student "+ (i+1));
			System.out.print("Enter marks: ");

			for(j=0;j<4;j++){
				number[i][j]=input.nextInt();
				total += number[i][j];
				
			}
			//calculate the total & average & chek the marks
			average = total/4.0;
			System.out.println("Average is: "+ average);
			if(average>=75){
				System.out.println("Overall Grade is : distinction");
			}
			else if(average>=50){
				System.out.println("Overall Grade is : credit");
			}
			else{
				System.out.println("Overall Grade is : Fail");
			}
			System.out.println();
		}
		
		
		
		
		
	}
}

		
		