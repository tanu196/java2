import java.util.Scanner;
public class CinemaApp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("===映画館へようこそ===");
		System.out.println("１：チケット購入");
		System.out.println("２：会員登録");
		System.out.println("メニューを選択してください：");
		
		String answer = sc.next();
		if(answer.equals("1")) {
			SaleTicket.buyTicket();
		}else if(answer.equals("2")) {
			MemberRegistration.register();
		}else {
			System.out.println("範囲外です");
		}
		
		
		
	}
}