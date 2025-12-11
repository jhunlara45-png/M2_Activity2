
public class Act2Main {

	public static void main(String[] args) {
		Car c1 = new Car("Morris Garrage","2023","Red");
		//Car c2 = new Car("Alto","Suzuki","2016");
		Car c2 = new Car();
		
		c2.setName("Suzuki Alto");
		c2.setYearmodel("2016");
		c2.setColor("Blue");
		
		System.out.println("----------------------");
		System.out.println("My Car Details");
		System.out.println("----------------------");
		System.out.println();

		System.out.println("Maker: " + c1.getName());
		System.out.println("Year: " + c1.getYearmodel());
		System.out.println("Color: " + c1.getColor());
		
		/*
		System.out.println();
		System.out.println("Maker: " + c2.getName());
		System.out.println("Year: " + c2.getYearmodel());
		System.out.println("Color: " + c2.getColor());
		*/
		c2.show();
	}
	
}
