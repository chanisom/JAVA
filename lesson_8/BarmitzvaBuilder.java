package lesson_8;

public class BarmitzvaBuilder extends Builder {

	public BarmitzvaBuilder(String date, String name) {
		super("Barmitzva", date, name);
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
