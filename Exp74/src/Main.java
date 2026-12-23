import java.io.FileReader;
import java.io.IOException;

public class Main {
	public static void main(String[] args) {
		
		try(FileReader fileReader = new FileReader("Alphabet.txt")){
			int date;
			
			while((date = fileReader.read()) != -1) {
				System.out.print((char)date);
			}
			
			
		}catch(IOException e) {
			System.out.println("読み取りに失敗しました。");
		}
		
		
		
		
	}
}