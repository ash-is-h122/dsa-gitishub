import java.util.Scanner;
import java.util.Arrays;
class Solution {
    public int[] twoSum(int[] nums, int target) {
        Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();
		int[] numbers = new int[size];
		
		System.out.print("enter the target element");
		for(i=0;i< size;i++){
			numbers[i]=sanner.nextInt();
		}
		System.out.println("enter the elements");
		target =scanner.nextInt();
		int[] result = twoSum(numbers, target);
		for (int i = 0; i < numbers.length; i++) {
			for (int j = i+1; j < numbers.length; j++){
				if(numbers[i]+numbers[j] == target){
					System.out.print("elemnt one " + i + " element two " + j);
				}
				
			}
		}
    }
}