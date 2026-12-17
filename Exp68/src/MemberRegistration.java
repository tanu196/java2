import java.util.Scanner;

public class MemberRegistration {
	static Scanner sc = new Scanner(System.in);

	public static void register() {
		boolean flag = false;
		while (!flag) {
			System.out.print("年齢を入力してください：");
			int age = sc.nextInt();

			try {
				if (age < 15 | 120 < age) {
					throw new IllegalArgumentException();
				}
				System.out.println("会員登録が完了しました");
				flag = false;

			} catch (IllegalArgumentException e) {
				System.out.println("年齢を再入力してください");
			}
		}
	}

}