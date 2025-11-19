package h3;

public class H3_main {
	public static void main(String[] args) {

int[][] einheiten = { { 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1 },

{ 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 } };

int input = 3010;
int index = 0;
		
		do {
			if ( einheiten [0][index] <= input) { 
				einheiten[1][index] = input / einheiten [0][index];
				input = input % einheiten [0][index];
			} index++;}
			while (input > 0 && index < einheiten[0].length);
				
			 for ( int i = 0; i< einheiten[0].length; i++) {
				System.out.println(einheiten[0][i] + " Cent: " + einheiten[1][i] + "x");
				
			}
	}}
				
			
			
		
	


