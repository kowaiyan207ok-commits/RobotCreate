package RobotCreate;

public class PickAndPlaceRobot extends Robot {
	private double precisionLevel;

	public PickAndPlaceRobot(String id, String name, int batteryLevel, String status, String location,double precisionLevel) {
		super(id, name, batteryLevel, status, location);
		this.precisionLevel=precisionLevel;
	}

	@Override
	public String performTask() {
		
		return "Picking and placing items with precision level : "+precisionLevel;
	}
	
	public String executePickAndPlace(String itemName,String targetZone) {
		return this.getName()+" is picking up "+itemName +" and moving it to "+targetZone+". (Precision Level: "+precisionLevel+")\n";
		
	}

	@Override
	public String toString() {
		return super.toString()+String.format("Precision Level :%.0f%%\n", precisionLevel);
	}
	
	public double getPrecisionLevel() {
		return precisionLevel;
	}
	

}
