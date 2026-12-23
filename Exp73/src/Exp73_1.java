import java.io.FileReader;
import java.io.IOException;

public class Exp73_1 {
	public static void main(String[] args) {
		try (FileReader fileReader = new FileReader("memo.txt");) {

			int date;

			while ((date = fileReader.read()) != -1) {
				System.out.println((char) date);
			}

		} catch (IOException e) {
			System.out.println("ファイルが見つかりません");
		}

	}
}