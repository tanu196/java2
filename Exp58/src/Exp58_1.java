import java.util.Collections;
import java.util.HashSet;
public class Exp58_1 {
	public static void main(String[] args) {
		HashSet<String> hashSet = new HashSet<>();
		Collections.addAll(hashSet , "田中" , "山本");
		System.out.println(hashSet);
		System.out.println(hashSet.size());
	}
}