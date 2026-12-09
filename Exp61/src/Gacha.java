import java.util.ArrayList;
import java.util.Random;

class Gacha<T> {

	private ArrayList<T> prizes = new ArrayList<>();
	private Random random = new Random();

	void addPrize(T prize) {
		prizes.add(prize);
	}

	T drawPrize() {
		int index = random.nextInt(prizes.size());
		return prizes.get(index);
	}

	void showPrize() {
		System.out.println(this.prizes);
	}

	<U>void drawPrizeWithBonus(U bonus) {
		T prize = drawPrize();   //ここU型にしたらT型からU型となりコンパイルエラーとなる

		System.out.println("景品：" + prize);
		System.out.println("ボーナス：" + bonus);
	}
}
