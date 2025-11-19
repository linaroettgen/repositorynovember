package h1;

public class H1_main {
public static void main(String[] args) {
	
	int [ ] myArray = {5,6,7,10};
    int [ ] reversedArray = new int[myArray.length];
    for (int i = 0; i < myArray.length; i++) {
    	reversedArray [i]= myArray[myArray.length - 1 - i];
    }
    System.out.print("Umgedrehtes Array: ");
    for (int i = 0; i < reversedArray.length; i++) {
        System.out.print(reversedArray[i] + " ");
    }
    
	 
 }
}
