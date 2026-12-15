import java.util.Scanner;

public class Exp66_2 {
	public static void main(String[] args) {
		String total;
		String people;
		Scanner sc = new Scanner(System.in);

		try {
			System.out.print("利用金額を入力：");
			total = sc.next();

			System.out.print("人数を入力：");
			people = sc.next();
			if (people.equals("0")) {
				System.out.println("人数は０人にできません");
			}

		} catch (NumberFormatException e) {
			System.out.println("金額と人数は数字で入力してください");
		} catch (Exception e) {
			System.out.println("例外発生");
		} finally {
			sc.close();
		}

	}
}