import java.util.ArrayList;
import java.util.Collections;
public class Exp53_1 {
	public static void main(String[] args) {
		ArrayList<String> recipe = new ArrayList<>();
		
		recipe.add("sugar");
		recipe.add("butter");
		recipe.add("water");
		
		for(String n : recipe) {
			System.out.println(n);
		}
		
		for(int i = 0 ; i < recipe.size(); i++) {
			System.out.println(i+1 + "番目の材料" + recipe.get(i));
		}
		
		
		Collections.sort(recipe);
		System.out.println(recipe);
		
		
		
	
		
		
		
	}
}