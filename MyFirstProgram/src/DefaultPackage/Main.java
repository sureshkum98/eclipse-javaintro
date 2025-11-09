
package DefaultPackage;
import java.util.Scanner;

public class Main{
	
 public static void main (String[] args) {

	 Scanner scanner = new Scanner(System.in);
	 int rows;
	 int column;
	 String symbol = "";
	 
	 System.out.println("Enter the rows: ");
	 rows = scanner.nextInt();
	 System.out.println("Enter the column: ");
	 column = scanner.nextInt();
	 System.out.println("Enter the symbol: ");
	 symbol = scanner.next();
	 
	 for (int i =1; i<= rows; i++) {
		 System.out.println();
		 for (int j = 1; j<=column; j++) {
			 System.out.print(symbol);
			 			 
		 }		 
	 }
	 

}
 

}
