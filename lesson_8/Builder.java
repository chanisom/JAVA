package lesson_8;

public abstract class Builder {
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
	
	
	public Builder(String type, String date, String name) {
		
		this.type = type;
		this.date = date;
		this.name = name;
	}
	
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getPhon() {
		return phon;
	}

	public Builder setPhon(int phon) {
		this.phon = phon;
		return this;
	}

	public int getStartHour() {
		return startHour;
	}

	public Builder setStartHour(int startHour) {
		this.startHour = startHour;
		return this;
	}

	public String getCatring() {
		return catring;
	}

	public Builder setCatring(String catring) {
		this.catring = catring;
		return this;

	}
	

	public String getFlowers() {
		return flowers;
	}

	public Builder setFlowers(String flowers) {
		this.flowers = flowers;
		return this;

	}

	public int getSeatsNum() {
		return seatsNum;
	}

	public Builder setSeatsNum(int seatsNum) {
		this.seatsNum = seatsNum;
		return this;

	}

	public int getTablesNum() {
		return tablesNum;
	}

	public Builder setTablesNum(int tablesNum) {
		this.tablesNum = tablesNum;
		return this;

	}

	public boolean isHasBar() {
		return hasBar;
	}

	public Builder setHasBar(boolean hasBar) {
		this.hasBar = hasBar;
		return this;
	}

	public boolean isHasAmplification() {
		return hasAmplification;
	}

	public Builder setHasAmplification(boolean hasAmplification) {
		this.hasAmplification = hasAmplification;
		return this;
	}

	public boolean isHasCalaChair() {
		return hasCalaChair;
	}

	public Builder setHasCalaChair(boolean hasCalaChair) {
		this.hasCalaChair = hasCalaChair;
		return this;
	}

	public boolean isHasScreen() {
		return hasScreen;
	}

	public Builder setHasScreen(boolean hasScreen) {
		this.hasScreen = hasScreen;
		return this;
	}

	public abstract Event build();
	
	public boolean validate() {
		if(date == null || tablesNum > seatsNum )
			return false;
		return true;
	}
}
