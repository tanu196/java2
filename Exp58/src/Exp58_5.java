import java.util.TreeSet;

public class Exp58_5 {
	public static void main(String[] args) {
		TreeSet<Integer> number = new TreeSet<>();
		number.add(10);
		number.add(20);
		number.add(30);
		number.add(40);
		number.add(50);
		
		System.out.println(number.first());
		System.out.println(number.last());
		
		
		
		System.out.println(number.higher(49));
		
	}
}