import java.util.ArrayList;
import java.util.Arrays;
public class Exp55_1 {
	public static void main(String[] args) {
		ArrayList<String> listName = new ArrayList<>(Arrays.asList(
				"佐藤"
				
				
				
				));
				
		System.out.println(listName);
		
		boolean flag = false;
		String name = "佐藤";
		
		for(int i = 0 ; i < listName.size() ; i++){
			if(listName.get(i).equals(name)){
				flag = true;
			}
		}
		if(flag == true) {
			System.out.println("みつかりました");
		}else {
			System.out.println("見つかりませんでした");
		}
		
		
		int index = listName.indexOf("藤波");
		
		if(index > 0) {
			System.out.println(index + "番に保存されています");
		}else {
			System.out.println("リストには含まれていませんでした");
		}
	}
}