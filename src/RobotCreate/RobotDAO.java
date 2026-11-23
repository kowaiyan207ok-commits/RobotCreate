package RobotCreate;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RobotDAO {
    private static final String DB_INSERT = "INSERT INTO Robot_logs(id, name, type, battery_level, status, zone_location, specific_attr) VALUES (?, ?, ?, ?, ?, ?, ?)";
    private static final String DB_SELECT = "SELECT * FROM Robot_logs";
    private static final String DB_UPDATE = "UPDATE Robot_logs SET name = ?, type = ?, battery_level = ?, status = ?, zone_location = ?, specific_attr = ? WHERE id = ?";
    private static final String DB_DELETE = "DELETE FROM Robot_logs WHERE id = ?";

    // 1. ADD (Insert Robot to Database)
    public boolean insertRobot(String id, String name, String type, int battery, String status, String zoneLocation, double specificAttr) {
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(DB_INSERT)) {
            pstmt.setString(1, id);
            pstmt.setString(2, name);
            pstmt.setString(3, type);
            pstmt.setInt(4, battery);
            pstmt.setString(5, status);
            pstmt.setString(6, zoneLocation);
            pstmt.setDouble(7, specificAttr);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // 2. SELECT (Get All Robots from Database)
    public List<Robot> getAllRobotsFromDB() {
        List<Robot> robotList = new ArrayList<>();
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(DB_SELECT);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                String id = rs.getString("id");
                String name = rs.getString("name");
                String type = rs.getString("type");
                int battery = rs.getInt("battery_level");
                String status = rs.getString("status");
                String zone = rs.getString("zone_location");
                double specificAttr = rs.getDouble("specific_attr");
                
                Robot robot = null;
                if (type.equalsIgnoreCase("Transport AGV")) {
                    robot = new TransportAGV(id, name, battery, status, zone, specificAttr);
                } else if (type.equalsIgnoreCase("Welding Arm")) {
                    robot = new WeldingArm(id, name, battery, status, zone, specificAttr);
                } else if (type.equalsIgnoreCase("Inspection Robot")) {
                    robot = new InspectionRobot(id, name, battery, status, zone, specificAttr);
                } else if (type.equalsIgnoreCase("Pick And Place Robot")) {
                    robot = new PickAndPlaceRobot(id, name, battery, status, zone, specificAttr);
                }
                
                if (robot != null) {
                    robotList.add(robot);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
        return robotList;
    }

    // 3. UPDATE (Update Robot in Database)
    public boolean updateRobotInDB(String id, String name, String type, int battery, String status, String zoneLocation, double specificAttr) {
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(DB_UPDATE)) {
            pstmt.setString(1, name);
            pstmt.setString(2, type);
            pstmt.setInt(3, battery);
            pstmt.setString(4, status);
            pstmt.setString(5, zoneLocation);
            pstmt.setDouble(6, specificAttr);
            pstmt.setString(7, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 4. DELETE (Delete Robot from Database)
    public boolean deleteRobotFromDB(String id) {
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(DB_DELETE)) {
            pstmt.setString(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}