import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Exp74_1 {
	public static void main(String[] args) {
		try(BufferedReader bufferedReader = new BufferedReader(new FileReader("Alphabet.txt"))){
//			String line1 = bufferedReader.readLine();
//			System.out.println(line1);
//			String line2 = bufferedReader.readLine();
//			System.out.println(line2);
//			String line3 = bufferedReader.readLine();
//			System.out.println(line3);
//			
//			String line4 = bufferedReader.readLine();
//			System.out.println(line4);
			
			String line;
			
			while((line = bufferedReader.readLine()) != null) {
				System.out.println(line);
			}
			
			
		}catch(IOException e) {
			System.out.println("ファイルが見つかりません");
		}
		
		
		
		
		
	}
}