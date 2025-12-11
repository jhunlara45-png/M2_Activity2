
public class Car {

		private String name;
		private String yearmodel;
		private String color;
		
	
		public Car() {
		}
		
		public Car(String name, String yearmodel, String color) {
			this.name = name;
			this.yearmodel=yearmodel;
			this.color=color;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getYearmodel() {
			//return yearmodel;
			return this.yearmodel;
		}

		public void setYearmodel(String yearmodel) {
			this.yearmodel = yearmodel;
		}

		public String getColor() {
			return color;
		}

		public void setColor(String color) {
			this.color = color;
		}
		
		public void show() {
			System.out.println();
			System.out.println("Maker: " + name);
			System.out.println("Year: " + yearmodel);
			System.out.println("Color: " + color);
			
		}

}
