import java.io.FileReader;
import java.io.IOException;

public class Exp73_2 {
	public static void main(String[] args) {
		StringBuilder sb = new StringBuilder();

		try (FileReader fileReader = new FileReader("shopping.txt");) {
			int date;

			while ((date = fileReader.read()) != -1) {
				sb.append((char) date);

			}
			System.out.println(sb.toString());
		} catch (IOException e) {
			System.out.println("ファイル失敗");
		}

	}
}