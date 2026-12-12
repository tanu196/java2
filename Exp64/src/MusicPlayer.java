public class MusicPlayer {
	private static int volume;

	static void setVolume(int volume) {
		try {
			if (volume < 0 || 100 < volume) {
				throw new IllegalArgumentException("音量が不正です");
			}
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}

		MusicPlayer.volume = volume;
	}

	static void showVolume() {
		System.out.println("音量：" + volume);
	}

}