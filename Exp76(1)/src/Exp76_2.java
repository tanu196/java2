import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Exp76_2 {
	public static void main(String[] args) {
		
		try(PrintWriter printWriter = new PrintWriter("memo_76_1.txt");
			FileWriter fileWriter = new FileWriter("memo_76_2.txt")){
				printWriter.print(65);
				fileWriter.write(65);
			}catch(IOException e) {
				System.out.println("ファイルを開けませんでした。");
			}
		
		
		
		
		
	}
}