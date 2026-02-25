package Task1;
import java.util.Scanner;

public class numberGame {
		public static void main(String[] args){
	        Scanner sc=new Scanner(System.in);
	        Random rmd = new Random();
	        int TotalAttempt=0,wins = 0;
	        	
	        while(true){
	            System.out.println("Enter the minimum number:");
	            int min=sc.nextInt();
	            System.out.println("Enter the maximum number:");
	            int max=sc.nextInt();
	            
	            int correct=rmd.genrate(max,min);
	            int A=0;
	            
	            while(true){
	        		System.out.println("Guesss a number between "+min+" and "+max);
	            	int g=sc.nextInt();
	                A++;
	                if(g>correct){
	                    System.out.println("It is Greater");
	                }
	                else if(g<correct){
	                    System.out.println("It is lower");	                          
	                }
	                else{
	                    System.out.println("Correct guess");
	                    wins++;
	                    break;
	                }
	            }
	            TotalAttempt=TotalAttempt+A;
	            System.out.println("Attempt="+A);
	            System.out.println("Wins="+wins);

	            double winrate=(double) wins/TotalAttempt*100;
	            System.out.printf("your winrate is %.2f%%\n",winrate);
	            System.out.println("Do you want to play again (yes / no)");
	            String PlayAgain=sc.next();
	            if(!PlayAgain.equalsIgnoreCase("y")){
	                sc.close();
	                System.exit(0);
	            }
	        }	    
	    }	    	    
}










