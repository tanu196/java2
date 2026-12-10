abstract class Gold{
	public abstract void num();
}



class Box{
	
	Gold gold = new Gold() {
		public void num() {}
	};
	
}