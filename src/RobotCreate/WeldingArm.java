package RobotCreate;

public class WeldingArm extends Robot{
	public WeldingArm(String id, String name, int batteryLevel, String status, String location,double maxTemperature) {
		super(id, name, batteryLevel, status, location);
		this.maxTemperature=maxTemperature;
	}



	private double maxTemperature;
	
	

	@Override
	public String performTask() {
		return "Welding Arm "+getId()+" is welding metal parts at "+this.maxTemperature+"℃.";
		
	}
	public String calibrateArm() {
		return("Welding Arm "+getId()+" is calibrating precision angless.\n");
   }



	@Override
	public String toString() {
		return super.toString()+String.format("MaxTemperature: %.0f℃\n", maxTemperature );
	}
	
	public double getMaxTemperature() {
		return maxTemperature;
	}
	

}
