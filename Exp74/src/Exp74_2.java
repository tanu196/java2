import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Exp74_2 {
	public static void main(String[] args) {
		
		try(BufferedReader bufferedReader = new BufferedReader(new FileReader("SSS.txt"));){
			String date;
			int count = 0;
			while((date = bufferedReader.readLine()) != null) {
				System.out.println(date);
				count++;
			}
			System.out.println("ファイルの行数：" + count + "行");
		}catch(IOException e) {
			System.out.println("ファイルが見つかりません");
		}
		
		
		
		
		
		
	}
}
