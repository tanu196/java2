import java.util.Scanner;
public class Date {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String[] mix = {
				"みかんジュース ",
				"緑茶",
				"コーヒー"
		};
		
		System.out.println("====商品一覧====");
		System.out.println("1:みかんジュース");
		System.out.println("2:緑茶");
		System.out.println("3:コーヒー");
		System.out.println();
		
		System.out.println("商品を選択してください：");
		int s = sc.nextInt();
	try {
		System.out.println("購入商品：" + mix[s]);
		System.out.println("商品購入処理を終了します。");		
	}catch(ArrayIndexOutOfBoundsException e) {
		System.out.println("商品番号が正しくありません");
	}finally {
		System.out.println(mix[s]);
		System.out.println("finallyだよ");
	}
		
		System.out.println("商品購入処理を終了します");
		sc.close();
	}

}