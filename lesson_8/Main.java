package lesson_8;

public class Main {

	public static void main(String[] args) {
		
		Event wedding = new WeddingBuilder("28/12/2026", "c")
				.setHasBar(true)
				.setSeatsNum(600)
				.setFlowers("flower")
				.build();
		
		System.out.println(wedding);
		
		Event barmitzva = new BarmitzvaBuilder("10/04/2027", "m")
				.setCatring("catring")
				.setHasBar(false)
				.setSeatsNum(100)
				.setHasCalaChair(false)
				.build();
		
		System.out.println(barmitzva);
		
		Event brit = new BritBuilder("09/12/2026", "d")
				.setSeatsNum(50)
				.setTablesNum(200)
				.setHasScreen(false)
				.build();
		
		System.out.println(brit);
	}
	

}
