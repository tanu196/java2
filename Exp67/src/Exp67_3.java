import java.util.Scanner;

public class Exp67_3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String[] items = { "回復薬", "魔法薬", "爆弾" };
		int[] stocks = { 5, 3, 2 };

		System.out.print("アイテム番号（0～2）：");
		String input = sc.nextLine();

		System.out.print("使用個数：");
		String countInput = sc.nextLine();

		try {
			int index = Integer.parseInt(input);
			int count = Integer.parseInt(countInput);

		} catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
			System.out.println("入力内容を確認してください");
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		} finally {
			System.out.println("アイテム使用処理を終了します");
			sc.close();
		}

	}
}
