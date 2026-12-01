package lesson_8;

public class WeddingBuilder extends Builder {

	public WeddingBuilder(String date, String name) {
		super("Wedding", date, name);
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
