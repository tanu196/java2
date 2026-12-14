import java.util.Scanner;
public class Exp65_2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("A・C・Nのどれか１文字を入力してください：");
			String answer = sc.next();
			
			try {
				if(answer.equals("A")){
					throw new ArrayIndexOutOfBoundsException("配列の要素外");
				}else if(answer.equals("C")) {
					throw new ClassCastException("予想外の型変換");
				}else if(answer.equals("N")){
					throw new NullPointerException("nullを参照");
				}else {
					System.out.println("選択肢以外の入力です、例外は発生しませんでした。");
				}
			}catch(RuntimeException e) {
				System.out.println(e.getMessage());
			}finally {
				System.out.println("例外クラスのcatch演習終了");
				sc.close();
			}
			
		
		
		
	}
}