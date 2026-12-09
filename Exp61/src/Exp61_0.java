public class Exp61_0 {

	public static void main(String[] args) {
		Gacha<String> gachaItem = new Gacha<>();

		gachaItem.addPrize("マスターソード");
		gachaItem.addPrize("ハイリアの盾");
		gachaItem.addPrize("ボムチュウ");

		gachaItem.showPrize();
		System.out.println("ガチャ結果：" + gachaItem.drawPrize());
		
		
		gachaItem.<Integer>drawPrizeWithBonus(500);
		gachaItem.<String>drawPrizeWithBonus("1000");
		
		
		

	}
}