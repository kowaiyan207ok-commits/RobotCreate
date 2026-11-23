package RobotCreate;

public class InspectionRobot  extends Robot{
	private double cameraResolution;

	public InspectionRobot(String id, String name, int batteryLevel, String status, String location,double cameraResolution) {
		super(id, name, batteryLevel, status, location);
        this.cameraResolution=cameraResolution;
	}

	@Override
	public String performTask() {
		
		return "Inspecting products with camera resolution: "+cameraResolution +"MP";
	}
	
	public String inspectProduct(String batchNumber) {
		return this.getName()+" is inspecting product batch "+batchNumber+"  using "+cameraResolution+" MP camera.\n";
	}

	@Override
	public String toString() {
		return super.toString()+String.format("Camera Resolution: %.0f MP\n", cameraResolution);
	}
	
	public double getCameraResolution() {
		return cameraResolution;
	}
	

}
