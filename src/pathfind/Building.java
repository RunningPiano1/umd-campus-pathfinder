package pathfind;

public class Building {

	
	private String name;
	private String address;
	private String coordinates;
	private String description;
	
	public Building(String name, String address, String coordinates, String description) {
		this.name = name;
		this.address = address;
		this.coordinates = coordinates;
		this.description = description;
	}
	 
	public String getName() {
		return name;
	}
	
	@Override
	public String toString() {
		return name + "\n" + address + "\n" + coordinates + "\n" + description + "\n";
	}
	
}
