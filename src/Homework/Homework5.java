package Homework;

public class Homework5 {

	public static void main(String[] args) {

		boolean allergies = true;
		boolean peanut = true;
		boolean lactose = false;
		
		if(allergies) {
		
			if(peanut) {
				System.out.println("dont eat peanut");
			}
			if(lactose) {
				System.out.println("dont eat lactose");
			}
		 
		}
		else {
			System.out.println("you are healthy");
		}
	}

}
