import java.util.Scanner;

public class SaleTicket {
	static Scanner sc = new Scanner(System.in);

	public static void buyTicket() {
		System.out.println("年齢を入力してください");
		int age = sc.nextInt();

		try {
			if (age < 15 || 120 > age) {
				throw new IllegalArgumentException();
			}
			System.out.println("チケットを購入しました");
		} catch (IllegalArgumentException e) {
			System.out.println("購入を中止します");
		}

	}
}