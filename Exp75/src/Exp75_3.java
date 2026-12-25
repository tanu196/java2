import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Exp75_3 {
	public static void main(String[] args) {
		try{
			BufferedWriter bw = new BufferedWriter(new FileWriter("ProductMenu_75.txt"));
			bw.write("バイク");
			bw.newLine();
			bw.write("ピアノ");
			bw.newLine();
			bw.write("プール");
			bw.newLine();
		} catch (IOException e) {
			System.out.println("書き込み失敗");
		}

	}
}