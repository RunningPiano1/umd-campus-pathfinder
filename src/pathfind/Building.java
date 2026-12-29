package pathfind;

public class Building implements Comparable<Building> {

	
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
		StringBuffer sb = new StringBuffer();
		sb.append(name).append("\n").append(address).append("\n").append(coordinates).append("\n").append(description).append("\n");
		return sb.toString();
	}

	@Override
	public int compareTo(Building b) {
		return this.getName().compareTo(b.getName());
	}
	
}
