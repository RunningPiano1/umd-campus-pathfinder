package pathfind;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;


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
	
	public String allBuildings() {
		List<Building> sorted = new ArrayList<>(adjacentList.keySet());
		Collections.sort(sorted);
		
		StringBuffer sb = new StringBuffer();
		sb.append("All Buildings\n\n");
		for (Building b : sorted) {
			sb.append(b.toString()).append("\n=========================\n=========================\n\n");
		}
		
		return sb.toString();
	}
	
	public String allNeighbors(String buildingName) {
		Building building = buildings.get(buildingName);
		if (building == null) {
			return "Building does not exist";
		}
		
		List<Path> neighbors = adjacentList.get(building);
		if (neighbors == null || neighbors.isEmpty()) {
			return "No neighbors found";
		}
		
		StringBuffer sb = new StringBuffer();
		sb.append(buildingName).append("'s ").append("neighbors\n\n");
		for (Path p : adjacentList.get(building)) {
			sb.append(p.getTarget()).append("\n=========================\n=========================\n\n");
		}
		
		return sb.toString();
	}
	
	public Set<Building> doBFS(String buildingName) {
	    if (buildingName == null) {
	        throw new IllegalArgumentException("Building name cannot be null");
	    }

	    Building start = buildings.get(buildingName);
	    Queue<Building> discovered = new LinkedList<>();
	    Set<Building> visited = new HashSet<>();
	    if (start == null) {
	        return visited;
	    }
	     
	    List<Path> startNeighbors = adjacentList.get(start);
	    if (startNeighbors == null || startNeighbors.isEmpty()) {
	        return visited;
	    }
	    
	    discovered.add(start);

	    while (!discovered.isEmpty()) {
	        Building curr = discovered.poll();
	        if (curr == null || !visited.add(curr)) {
	        		continue;
	        }
	        
	        List<Path> neighbors = adjacentList.get(curr);
	        if (neighbors == null) {
	            continue;
	        }

	        for (Path p : neighbors) {
	            Building target = p.getTarget();
	            if (target != null && !visited.contains(target)) {
	                discovered.add(target);
	            }
	        }
	    }

	    return visited;
	}
	
	public Set<Building> doDFS(String buildingName) {
		if (buildingName == null) {
	        throw new IllegalArgumentException("Building name cannot be null");
	    }
		
		Building start = buildings.get(buildingName);
		Deque<Building> discovered = new ArrayDeque<>();
		Set<Building> visited = new HashSet<>();
		
		if (start == null) {
			return visited;
		}
		
		List<Path> startNeighbors = adjacentList.get(start);
		if (startNeighbors == null || startNeighbors.isEmpty()) {
			return visited;
		}
		
		discovered.add(start);
		
		while (!discovered.isEmpty()) {
			Building curr = discovered.pop();
			if (curr == null || !visited.add(curr)) {
				continue;
			}
			
			List<Path> neighbors = adjacentList.get(curr);
			if (neighbors == null) {
	            continue;
	        }
			
			for (Path p : neighbors) {
				Building target = p.getTarget();
				if (target != null && !visited.contains(target)) {
					discovered.add(target);
				}
			}
		}
		
		return visited;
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
        System.out.println(c.allBuildings());
	}

}
