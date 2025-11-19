package h2;

public class H2_main {
	public static void main(String[] args) {
		int[] a = {0,0,0,0,0,0,0,0,0};
		int index = 8;
		int n = 94;
		int digits = 0;
		while (n > 0) {
		
		 
		a[index] = n % 10;
		n = n/ 10;
		index--;
		digits++;}
		
		
		// Ausgabe des Arrays
        System.out.print("Array: ");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");}
        

		
		
		System.out.print("Ziffern" + digits);
		}
	
	}

