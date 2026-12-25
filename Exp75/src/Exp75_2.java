import java.io.FileWriter;
import java.io.IOException;

public class Exp75_2 {
	public static void main(String[] args) {
		
		
		try {
			FileWriter fw = new FileWriter("shopping_75.txt");
			fw.write("板チョコ一枚");
			fw.close();
		}catch(IOException e) {
			System.out.println("書き込みに失敗しました");
		}
		
		
	}
}