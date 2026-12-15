import java.util.Scanner;
public class Exp65_3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("整数を入力してください");
		int  num = sc.nextInt();
		
		try {
			if(num > 5) {
				throw new Exception();
			}
			System.out.println("入力された数値" + num);
		}catch(Exception e) {
			System.out.println("チェック例外が発生しました");
		}
		
		
		
		
		
		
	}
}