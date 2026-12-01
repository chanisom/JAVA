package lesson_8;

public class Event {
	private String type;
	private String date;
	private String name;
	private int phon;
	private int startHour;
	private String catring;
	private String flowers;
	private int seatsNum;
	private int tablesNum;
	private boolean hasBar;
	private boolean hasAmplification;
	private boolean hasCalaChair;
	private boolean hasScreen;
	
	public Event(Builder builder) {
		this.type = builder.getType();
		this.date = builder.getDate();
		this.name = builder.getName();
		this.phon = builder.getPhon();
		this.startHour = builder.getStartHour();
		this.catring = builder.getCatring();
		this.flowers = builder.getFlowers();
		this.seatsNum = builder.getSeatsNum();
		this.tablesNum = builder.getTablesNum();
		this.hasBar = builder.isHasBar();
		this.hasAmplification = builder.isHasAmplification();
		this.hasCalaChair = builder.isHasCalaChair();
		this.hasScreen = builder.isHasScreen();
	}
	
	
	public String getType() {
		return type;
	}

	public String getDate() {
		return date;
	}

	public String getName() {
		return name;
	}

	public int getPhon() {
		return phon;
	}

	public int getStartHour() {
		return startHour;
	}

	public String getCatring() {
		return catring;
	}
	
	public String getFlowers() {
		return flowers;
	}

	public int getSeatsNum() {
		return seatsNum;
	}

	public int getTablesNum() {
		return tablesNum;
	}

	public boolean isHasBar() {
		return hasBar;
	}

	public boolean isHasAmplification() {
		return hasAmplification;
	}

	public boolean isHasCalaChair() {
		return hasCalaChair;
	}

	public boolean isHasScreen() {
		return hasScreen;
	}
	
	@Override
	public String toString() {
		return "Event [type=" + type + ", date=" + date + ", name=" + name + ", phon=" + phon + ", startHour="
				+ startHour + ", catring=" + catring + ", flowers=" + flowers + ", seatsNum=" + seatsNum
				+ ", tablesNum=" + tablesNum + ", hasBar=" + hasBar + ", hasAmplification=" + hasAmplification
				+ ", hasCalaChair=" + hasCalaChair + ", hasScreen=" + hasScreen + "]";
	}

	
}
