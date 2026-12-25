import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Exp76_1 {
	public static void main(String[] args) {
		try (PrintWriter printWriter = new PrintWriter(new FileWriter("shopping_76.txt"))) {
			printWriter.printf("平均価格は%.1f円です", 123.5);
		} catch (IOException e) {
			System.out.println("ファイルを開けませんでした");
		}
	}
}