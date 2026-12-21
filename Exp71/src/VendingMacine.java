public class VendingMacine {
	private int stock;
	
	public VendingMacine(int stock) {
		this.stock = stock;
	}
	
	public void buy(int num) {
		if(num <= 0) {
			throw new IllegalArgumentException("商品の購入個数が不正です");
		}else if(num == 0) {
			throw new IllegalArgumentException("商品が売り切れました");
		}else if(num > stock){
			throw new IllegalArgumentException("在庫不足です");
		}
		System.out.println("商品を" + num + "本、購入しました");
		stock -= num;
		System.out.println("現在の在庫数：" + stock + "本");
		
	}
	
	
	
	
}