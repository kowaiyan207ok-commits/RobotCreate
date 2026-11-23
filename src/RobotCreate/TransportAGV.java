package RobotCreate;

public class TransportAGV extends Robot{
	public TransportAGV(String id, String name, int batteryLevel, String status, String location,double loadCapacity) {
		super(id, name, batteryLevel, status, location);
		this.loadCapacity=loadCapacity;
	}


	private double loadCapacity;

	

	
	@Override
	public String performTask() {
		return("AGV Robot "+getId()+" is currently transporting warehouse items........");
		
	}	
	public String dockAtChargingStation() {
		return("AGV Robot "+getId()+" is docking to charge battery. \n");
	}
		
	
	@Override
	public String toString() {
		return super.toString()+String.format("LoadCapacity: %.2f\n", loadCapacity) ;
	}
	
	public double getLoadCapacity() {
		return loadCapacity;
	}


	

}
