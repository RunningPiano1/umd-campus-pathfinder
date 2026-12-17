package pathfind;

public class Path {

	
	private Building target;
	private int walkingMin;
	
	public Path(Building target, int walkingMin) {
		this.target = target;
		this.walkingMin = walkingMin;
	}
	
	private Building getTarget() {
		return target;
	}
	
	@Override
	public String toString() {
		return "Heading towards: " + target.getName() + "\n" + "(" + walkingMin + " min)";
	}
}
