import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("利用金額を入力：");
		String total = sc.nextLine();

		System.out.print("人数を入力：");
		String people = sc.nextLine();

		try {
			int totalNum = Integer.parseInt(total);
			int peopleNum = Integer.parseInt(people);

			int payment = totalNum / peopleNum;

			System.out.println("1 人あたりの金額：" + payment + "円");

		} catch (NumberFormatException e) {
			System.out.println("金額と人数は数字で入力してください");

		} catch (ArithmeticException e) {
			System.out.println("人数は 0 人にできません");

		} catch (RuntimeException e) {
			System.out.println("計算を強制終了します");
		}

		sc.close();
	}
}