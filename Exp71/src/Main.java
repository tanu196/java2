public class Main {
	public static void main(String[] args) {
		try(VendingMacine vc = new VendingMacine(0);) {
			vc.buy(0);
		}catch(SoldOutException e) {
			System.out.println(e.getMessage());
		}catch(ShrtageOfStockException e) {
			System.out.println(e.getMessage());
		}catch(Exception e ) {
			System.out.println(e.getMessage());
		}
	}
}