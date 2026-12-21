public class Main {
	static int test() {
		try {
			System.out.print("A");
			return 10;
		} finally {
			System.out.print("B");
		}
	}

	public static void main(String[] args) {
		System.out.print(test());
	}
}