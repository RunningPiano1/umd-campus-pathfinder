package pathfind;

public class Path {

	
	private Building target;
	private int walkingMin;
	
	public Path(Building target, int walkingMin) {
		this.target = target;
		this.walkingMin = walkingMin;
	}
	
	public Building getTarget() {
		return target;
	}
	
	@Override
	public String toString() {
		StringBuffer sb = new StringBuffer();
		sb.append("Heading towards: ").append(target.getName()).append("\n").append("(").append(walkingMin).append(" min)");
		return sb.toString();
	}
}
