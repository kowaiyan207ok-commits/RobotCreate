package RobotCreate;

import java.util.ArrayList;
import java.util.List;

public class RobotControlCenter {
	
	private List<Robot> robotList;
	
	public RobotControlCenter() {
		this.robotList=new ArrayList<>();
	}
	
	public boolean addNewRobot(Robot newRobot) {
		if(newRobot==null|| findRobotById(newRobot.getId())!=null) {
			return false;
		}
       robotList.add(newRobot);
       return true;
      
	}
	public List<Robot> getAllRobot(){
		return new ArrayList<>(robotList);
	}

	private Robot findRobotById(String id) {
		for(Robot r:robotList) {
			if(r.getId().equalsIgnoreCase(id)) {
				return r;
			}
		}
		return null;
	}
	
	
	public boolean updateRobot(String id, String name, String type, int battery, String status, String location, double specificAttr) {
	    
	   
	    Robot existingRobot = findRobotById(id);
	    
	    if (existingRobot == null) {
	        return false; 
	    }
	   
	    
	    // ၃။ ရှာတွေ့ထားတဲ့ object ရဲ့ list ထဲက index နံပါတ်ကို ယူမည်
	    int index = robotList.indexOf(existingRobot);
	    
	    // ၄။ ရွေးချယ်ထားသော Type အလိုက် Object အသစ် တည်ဆောက်မည်
	    Robot updatedRobot = null;
	    switch (type) {
	        case "Transport AGV":
	            updatedRobot = new TransportAGV(id, name, battery, status, location, specificAttr);
	            break;
	        case "Welding Arm":
	            updatedRobot = new WeldingArm(id, name, battery, status, location, specificAttr);
	            break;
	        case "Inspection Robot":
	            updatedRobot = new InspectionRobot(id, name, battery, status, location, specificAttr);
	            break;
	        case "Pick And Place Robot":
	            updatedRobot = new PickAndPlaceRobot(id, name, battery, status, location, specificAttr);
	            break;
	        default:
	            return false;
	    }
	    
	    // ၅။ တွေ့ရှိထားသည့် index နေရာတွင် Object အသစ်ဖြင့် အစားထိုးမည်
	    if (updatedRobot != null && index != -1) {
	        robotList.set(index, updatedRobot);
	        return true; // အောင်မြင်သည်
	    }
	    
	    return false;
	}
	public boolean deleteRobot(String id) {
		Robot robot=findRobotById(id);
		if(robot!=null) {
			
				robotList.remove(robot);
				return true;
			
		}
		return false;
	}
	public String executeAllTasks() {
		StringBuilder resultLog=new StringBuilder("***Executing All Robot Tasks***\n"+"\n");
		if(robotList.isEmpty()) {
			return "System Alert:No robots registered in the control center.\n";
			
		}
		for(Robot r:robotList) {
			if(r instanceof TransportAGV) {
				resultLog.append(r.performTask()).append("\n");
				resultLog.append(((TransportAGV) r).dockAtChargingStation()).append("\n");
				
			}
			else if(r instanceof WeldingArm) {
				resultLog.append(r.performTask()).append("\n");
				resultLog.append(((WeldingArm) r).calibrateArm()).append("\n");
			}
			else if(r instanceof PickAndPlaceRobot) {
				resultLog.append(r.performTask()).append("\n");
				resultLog.append(((PickAndPlaceRobot) r).executePickAndPlace("Default Box", r.getLocation())).append("\n");
			}
			else if(r instanceof InspectionRobot) {
				resultLog.append(r.performTask()).append("\n");
				resultLog.append(((InspectionRobot) r).inspectProduct("H449a99b")).append("\n");
				
			}
		}
		return resultLog.toString();
	}
   
}
