public class SoldOutException extends RuntimeException{
	SoldOutException(){
		
	}
	SoldOutException(String message){
		super(message);
	}
}