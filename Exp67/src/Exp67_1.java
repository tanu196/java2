import java.util.Scanner;

class Exp67_1 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("A・C・N のどれかを入力してください：");
		String str = scanner.nextLine();

		try {
			if (str.equals("A")) {
				throw new ArrayIndexOutOfBoundsException("配列範囲外");
			} else if (str.equals("C")) {
				throw new ClassCastException("型変換うまくできてないよ");
			} else if (str.equals("N")) {
				throw new NullPointerException("null参照している");
			}
			System.out.println("選択肢以外の入力です、例外は発生しませんでした");
		} catch (RuntimeException e) {
			System.out.println(e.getMessage());
		}
	}

}