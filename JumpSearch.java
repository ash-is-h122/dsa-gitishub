import java.lang.Math;
import java.util.Scanner;
class JumpSearch{
public static void main (String[] args){
	Scanner scanner = new Scanner(System.in);
	
	System.out.println("enter the size of array");
	int size = scanner.nextInt() ;
	
	int[] number = new int[size]; 
	System.out.println("enter the array");
	for(int i = 0;i< size;i++){
		number[i]=scanner.nextInt();	
		}
	
	int jump = (int)Math.sqrt(number.length);
		System.out.println("enter the number");
		int target = scanner.nextInt() ;
		int high =0;
		int low =0;
	for(int i = 0; i < size;i+=jump){
		if(number[i] == target){
			System.out.println("found at "+i);
		}
		else if(number[i] < target){
			low = i+1;	
		}
		else{
			high = i-1;
		}
	}
	for(int i = low; i <= high;i++){
		if(number[i] == target){
			System.out.println("found at "+i);
		}
	}
	
	
	}


}