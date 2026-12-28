package pathfind;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Central {

	private Map<String, Building> buildings = new HashMap<>();
	private Map<Building, List<Path>> adjacentList = new HashMap<>();
	
	public void addBuilding(Building building) {
		buildings.put(building.getName(), building);
		adjacentList.put(building, new ArrayList<>());
	}
	
	public void addPath(String startName, String endName, int minutes) {
		Building start = buildings.get(startName);
		Building end = buildings.get(endName);
		
		if (start != null && end != null) {
			adjacentList.get(start).add(new Path(end, minutes));
			adjacentList.get(end).add(new Path(start, minutes));
		}
	}
	
	public String allNeighbors(String buildingName) {
		Building building = buildings.get(buildingName);
		if (building == null) {
			return "Building does not exist";
		}
		StringBuffer sb = new StringBuffer();
		for (Path p : adjacentList.get(building)) {
			sb.append(p.getTarget()).append("\n=========================\n=========================\n\n");
		}
		
		return sb.toString();
	}
	
	public static void main(String[] args) {
		Central c = new Central();
		Building iribe = new Building("Iribe", "33E", "(13, 59)", "Computer Science Building");
		Building mckeldin = new Building("McKeldin", "35F", "(50, 56)", "Library");
		Building stamp = new Building("Stamp", "12A", "(30, 40)", "Student Union");
		c.addBuilding(iribe);
		c.addBuilding(mckeldin);
		c.addBuilding(stamp);
		c.addPath("Iribe", "Stamp", 4);    
        c.addPath("Stamp", "McKeldin", 3); 
        c.addPath("Iribe", "McKeldin", 8);
        System.out.println(c.allNeighbors("Iribe"));
	}

}
