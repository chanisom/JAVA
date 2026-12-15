package ex_Exceptions;

public class ShortFirstName extends Exception {
	
	public ShortFirstName() {
		super("השם קטן מ-2 תווים.");
	}
}
