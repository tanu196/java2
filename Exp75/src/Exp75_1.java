import java.io.FileWriter;
import java.io.IOException;
public class Exp75_1 {
	public static void main(String[] args) {
		try(FileWriter fileWriter = new FileWriter("shopping_75.txt")){
			fileWriter.write("牛乳２本\n");
			fileWriter.write("白米５kg\n");
			fileWriter.write("豚肉５００g");
			
		}catch(IOException e) {
			System.out.println("書き込みに失敗しました");
		}
		
		
		
	}
}
