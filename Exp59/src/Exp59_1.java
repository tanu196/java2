import java.util.HashMap;

public class Exp59_1 {
	public static void main(String[] args) {
		HashMap<String , String> studentBaseInfo = new HashMap<>();
		
		studentBaseInfo.put("bsi0901", "田中");
		studentBaseInfo.put("bsi0902", "鈴木"); 
		studentBaseInfo.put("bsi0903", "佐藤"); 
		studentBaseInfo.put("bsi0902", "高橋"); 
		
		
		System.out.println(studentBaseInfo);
		System.out.println(studentBaseInfo.size());
		
		System.out.println(studentBaseInfo.get("bsi0901"));
		
		studentBaseInfo.remove("bsi0903");
		
		System.out.println(studentBaseInfo);
		
		System.out.println(studentBaseInfo.containsKey("bsi0903"));
		System.out.println(studentBaseInfo.containsValue("田中"));
		
	}
}