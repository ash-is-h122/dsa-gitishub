import java.util.LinkedList;
public class Likemain{
	
	public static void main(String[] args){
		LinkedList<String> list = new LinkedList<>();
		list.add("Java");
		list.add("Python");
		list.addFirst("langueges");
		list.addLast("C++");
		list.remove();
		System.out.println(list);
	}
}