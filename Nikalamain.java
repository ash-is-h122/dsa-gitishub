import java.util.LinkedList;
import java.util.Scanner;
public class Nikalamain{
	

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
		System.out.print("number to be removed");
        int val = scanner.nextInt();
		
		
		
		for(int i = 0;i< head.size();i++){
			if(head.get(i)==val){
				head.remove(i);
			}
		}
			System.out.println(head);
}

}