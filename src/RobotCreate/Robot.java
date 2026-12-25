package RobotCreate;

public abstract class Robot {
    private String id;
    private String name;
    private int batteryLevel;
    private String status;
    private String location;
    
    
    public Robot(String id, String name,int batteryLevel, String status,String location) {
		
		this.id = id;
		this.name=name;
		this.batteryLevel = batteryLevel;
		this.status = status;
		this.location=location;
	}
    
    
    
	
	
    public String getId() {
		return id;
	}

    public void setId(String id) {
		this.id = id;
	}
    public String getName() {
		return name;
	}
    public void setName(String name) {
		this.name = name;
	}

    public int getBatteryLevel() {
		return batteryLevel;
	}

    public void setBatteryLevel(int batteryLevel) {
		this.batteryLevel = batteryLevel;
	}

    public String getStatus() {
		return status;
	}

    public void setStatus(String status) {
		this.status = status;
	}
    public String getLocation() {
	return location;
   }

    public void setLocation(String location) {
	this.location = location;
   }
   


public abstract String performTask();


@Override
public String toString() {
	   String message=String.format("Robot Id: %s\nName: %s\nBattery Level: %d%%\nStatus: %s\nLocation: %s\n ",id,name,batteryLevel,status,location);
	return message  ;
}

}	

