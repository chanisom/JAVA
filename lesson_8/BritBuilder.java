package lesson_8;

public class BritBuilder extends Builder {

	public BritBuilder(String date, String name) {
		super("Brit", date, name);
	}

	@Override
	public Event build() {
		if(!validate())
			System.out.println("invalid values");
		else
			return new Event(this);
		return null;
	}
	
	


		
}



