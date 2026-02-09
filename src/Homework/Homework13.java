package Homework;

public class Homework13 {

	public static void main(String[] args) {

		String [][] countries = {
				{"USA", "Canada"}, //north america
				{"Brazil", "Argentina","Peru"},//south america
				{"Denmark","Germany"},//europe
				{"China","Japan"},//asia
				{"Chad", "Ghana","Egypt"}//africa
				
		};
		//basic for loop solution
		
		int total = 0;
		for(int i = 0; i<countries.length;i++) {
		    for(int j = 0; j<countries[i].length; j++) {
		    	total++;
		    	
		    }
		}
		System.out.println("total is " + total);
		
		//enhance for loop
		int total2 = 0;
		for(String[] row : countries) {
			for(String item: row) {
				total2++;
			}
			
		}
		System.out.println("total is " + total2);
	}

}
