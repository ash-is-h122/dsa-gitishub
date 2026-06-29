import java.util.LinkedList;
import java.util.Scanner;
public class middlemain{
	

	public static void main(String[] args){
		LinkedList<Integer> head = new LinkedList<>();
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("How many integers do you want to enter? ");
        int count = scanner.nextInt();
		
		System.out.print("enter numbers");
		for(int i = 0;i< count;i++){
			int num = scanner.nextInt();
			head.add(num);
		}
		
		for(int i=0;i<count/2;i++){
			head.remove();
		}		
	System.out.println(head);
}

}