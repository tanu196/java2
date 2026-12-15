import java.util.Scanner;

public class Exp66_1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String[] items = { "ミカンジュース", "緑茶", "コーヒー" };
		System.out.println("ーーー自動販売機ーーー");

		System.out.println("１：ミカンジュース");
		System.out.println("２：緑茶");
		System.out.println("３：コーヒー");

		try {
			System.out.println("飲み物を選択してください：");
			String input = sc.next();
			int choice = Integer.parseInt(input);
			System.out.println("選んだ商品：" + items[choice - 1]);
		} catch (NumberFormatException e) {
			System.out.println("数字で入力してください");
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("選択された商品番号はありません");
		} finally {
			sc.close();
		}

	}
}