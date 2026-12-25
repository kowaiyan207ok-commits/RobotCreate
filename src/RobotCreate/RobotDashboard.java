package RobotCreate;

import java.awt.*;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;


import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;



import com.formdev.flatlaf.themes.FlatMacLightLaf;
import javax.swing.event.DocumentListener;
public class RobotDashboard extends JFrame {
	private JTextField txtSearch;
	private JComboBox<String> cmbFilterType;
    private JTable robotTable;
    private DefaultTableModel tableModel;
    private JTextField txtId, txtName, txtBattery, txtLocation, txtSpecificAttr;
    private JComboBox<String> cmbType, cmbStatus;
    private JTextArea txtLogArea;
    
    // KPI Labels များ
    private JLabel lblTotalVal, lblActiveVal, lblChargingVal, lblBatteryVal;
    
    private RobotDAO robotDAO;
    private RobotControlCenter controlCenter;
    private static final int Col_STATUS=4;

    public RobotDashboard() {
        robotDAO = new RobotDAO();
        controlCenter = new RobotControlCenter();

        setTitle("Industrial Robot Control & Monitoring Dashboard");
        setSize(1292, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Initialize UI Components
        initUI();
        
       TableRowSorter<DefaultTableModel>sorter=new TableRowSorter<>(tableModel);
       robotTable.setRowSorter(sorter);
       robotTable.getTableHeader().setReorderingAllowed(false);
       txtSearch.getDocument().addDocumentListener(new DocumentListener() {
    	    
			@Override
			public void insertUpdate(DocumentEvent e) {
				
				applyFilters();
			}
			@Override
			public void removeUpdate(DocumentEvent e) {
				
				applyFilters();
			}
			@Override
			public void changedUpdate(DocumentEvent e) {
				
				applyFilters();
			}
    	});

    	cmbFilterType.addActionListener(e -> applyFilters());
        // ဇယားခေါင်းစဉ် (Table Header) ကို ဒီဇိုင်းဆန်းသစ်ခြင်း
        JTableHeader header=robotTable.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {

			@Override
			public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
					boolean hasFocus, int row, int column) {
				
				Component c= super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
				c.setBackground(new Color(200,230,0));
				c.setForeground(Color.black);
				c.setFont(new Font("Segoe UI",Font.BOLD,12));
				setBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(190,109,150)));
				setHorizontalAlignment(JLabel.CENTER);
				return c;
			}
        	
        });
        	
        
             
        // Load initial data from Database into Memory & Table
        loadDataToSystemAndTable();
    }
      
    private void initUI() {
        // --- 1. TOP TITLE PANEL & KPI CARDS CONTAINER ---
        JPanel northContainer = new JPanel(new BorderLayout());
        
        // Title Panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(0, 50, 120));
        JLabel lblTitle = new JLabel("INDUSTRIAL ROBOT CONTROL CENTER DASHBOARD");
        lblTitle.setForeground(new Color(200,250,0));
        lblTitle.setFont(new Font("Montserrat", Font.BOLD, 20));
        titlePanel.add(lblTitle);
        northContainer.add(titlePanel, BorderLayout.NORTH);

        // KPI Summary Cards Panel (4 Cards)
        JPanel kpiPanel = new JPanel(new GridLayout(1, 4, 8, 0));
        kpiPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        kpiPanel.setBackground(new Color(235, 240, 245));

        JPanel cardTotal = createKPICard("TOTAL ROBOTS", lblTotalVal = new JLabel("0"), new Color(41, 128, 185));
        JPanel cardActive = createKPICard("ACTIVE ROBOTS", lblActiveVal = new JLabel("0"), new Color(39, 174, 96));
        JPanel cardCharging = createKPICard("CHARGING ROBOTS", lblChargingVal = new JLabel("0"), new Color(230, 126, 34));
        JPanel cardBattery = createKPICard("AVG BATTERY", lblBatteryVal = new JLabel("0%"), new Color(142, 68, 173));

        // ကတ်ပြားများကို နှိပ်လျှင် Quick Filter ဖြစ်စေရန် MouseListener ထည့်ခြင်း
        cardTotal.addMouseListener(new MouseAdapter() {

			@Override
			public void mousePressed(MouseEvent e) {
				
				filterTableByStatus(null);
			}
        	
		});
        cardActive.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) { filterTableByStatus("Active"); }
        });
        cardCharging.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) { filterTableByStatus("Charging"); }
        });

        kpiPanel.add(cardTotal);
        kpiPanel.add(cardActive);
        kpiPanel.add(cardCharging);
        kpiPanel.add(cardBattery);

        northContainer.add(kpiPanel, BorderLayout.CENTER);
        add(northContainer, BorderLayout.NORTH);

        // --- 2. CENTER PANEL (Split: Form on Left, Table & Logs on Right) ---
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        
        // --- LEFT PANEL: FORM & BUTTONS ---
        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(41,128,185), 2),
                "Robot Management Form",
                TitledBorder.DEFAULT_JUSTIFICATION, 
                TitledBorder.DEFAULT_POSITION, 
                new Font("Montserrat", Font.BOLD, 15),
                new Color(255,0,0)
            )
        );

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtId = new JTextField(15);
        txtName = new JTextField(15);
        cmbType = new JComboBox<>(new String[]{"Transport AGV", "Welding Arm", "Inspection Robot", "Pick And Place Robot"});
        cmbType.setPrototypeDisplayValue("Pick And Place Robot");
        txtBattery = new JTextField(15);
        cmbStatus = new JComboBox<>(new String[]{"Active", "Idle", "Charging", "Maintenance"});
        txtLocation = new JTextField(15);
        txtSpecificAttr = new JTextField(15);

        int row = 0;
        addFormRow(formPanel, gbc, row++, "Robot ID:", txtId);
        addFormRow(formPanel, gbc, row++, "Name:", txtName);
        addFormRow(formPanel, gbc, row++, "Robot Type:", cmbType);
        addFormRow(formPanel, gbc, row++, "Battery Level (%):", txtBattery);
        addFormRow(formPanel, gbc, row++, "Status:", cmbStatus);
        addFormRow(formPanel, gbc, row++, "Location/Zone:", txtLocation);
        
        JLabel lblSpecific = new JLabel("Load Capacity (Kg):");
        Dimension fixedLabelSize = new Dimension(150, 25);
        lblSpecific.setPreferredSize(fixedLabelSize);
        lblSpecific.setMinimumSize(fixedLabelSize);
        lblSpecific.setMaximumSize(fixedLabelSize);
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(lblSpecific, gbc);
        gbc.gridx = 1;
        gbc.gridy = row++;
        formPanel.add(txtSpecificAttr, gbc);
        
        cmbType.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    String selectType = (String) cmbType.getSelectedItem();
                    if (selectType.equalsIgnoreCase("Transport AGV")) {
                        lblSpecific.setText("Load Capacity (Kg):");
                    } else if (selectType.equalsIgnoreCase("Welding Arm")) {
                        lblSpecific.setText("Temperature (℃):");
                    } else if (selectType.equalsIgnoreCase("Inspection Robot")) {
                        lblSpecific.setText("Camera Res (MP):");
                    } else if (selectType.equalsIgnoreCase("Pick And Place Robot")) {
                        lblSpecific.setText("Precision Level (%):");
                    }
                }
            }
        });

        // Buttons Panel
        JPanel btnPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        JButton btnAdd = createStyledButton("Add Robot", new Color(39, 174, 96));
        JButton btnUpdate = createStyledButton("Update", new Color(41, 128, 185));
        JButton btnDelete = createStyledButton("Delete", new Color(192, 57, 43));
        JButton btnClear = createStyledButton("Clear Form", new Color(255, 255, 0));

        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);

        leftPanel.add(formPanel, BorderLayout.CENTER);
        leftPanel.add(btnPanel, BorderLayout.SOUTH);

        // --- RIGHT PANEL: TABLE & TASK LOGS ---
        JPanel rightPanel = new JPanel(new BorderLayout(5, 5));
        txtSearch=new JTextField(15);
        cmbFilterType=new JComboBox<>(new String[] {
        		"All Types","Transport AGV","Welding Arm","Inspection Robot","Pick And Place Robot"
        });
        txtSearch.putClientProperty("JTextField.placeholderText", "🔍 Search By ID ");
       
        
        txtSearch.putClientProperty("JTextField.showClearButton",true);
        txtSearch.putClientProperty("JComponent.roundRect", true);
        JPanel  searchBar=new JPanel(new FlowLayout());
        searchBar.add(txtSearch);
        searchBar.add(cmbFilterType);
        rightPanel.add(searchBar,BorderLayout.NORTH);
        
        // Table for Robots
        String[] columns = {"ID", "Name", "Type", "Battery", "Status", "Location", "Specific Attr"};
        tableModel = new DefaultTableModel(columns, 0) {

			@Override
			public boolean isCellEditable(int row, int column) {
				
				return false;
			}
        	
        };
        robotTable = new JTable(tableModel);
        robotTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        robotTable.setAutoCreateRowSorter(true);
        robotTable.getTableHeader().setReorderingAllowed(false);
        robotTable.getTableHeader().setResizingAllowed(false);
        JScrollPane tableScroll = new JScrollPane(robotTable);
        tableScroll.setBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(41,128,185), 2),
                "Registered Robots Database",
                TitledBorder.DEFAULT_JUSTIFICATION,
                TitledBorder.DEFAULT_POSITION,
                new Font("Segoe UI", Font.BOLD, 12),
                new Color(255,0,0)
            )
        );

        // Task Execution Log Area
        txtLogArea = new JTextArea(8, 20);
        txtLogArea.setEditable(false);
        txtLogArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane logScroll = new JScrollPane(txtLogArea);
        logScroll.setBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(41,128,185), 2),
                "Robot Execution Logs & Tasks",
                TitledBorder.DEFAULT_JUSTIFICATION,
                TitledBorder.DEFAULT_POSITION,
                new Font("Segoe UI", Font.BOLD, 12),
                new Color(255,0,0)
            )
        );

        // Execute Tasks & Export CSV Buttons Side-by-Side
        JButton btnExecuteTasks = createStyledButton("Execute All Robot Tasks", new Color(142, 68, 173));
        JButton btnExportCsv = createStyledButton("Export to CSV", new Color(39, 174, 96));

        JPanel actionButtonsPanel = new JPanel(new GridLayout(1, 2, 5, 0));
        actionButtonsPanel.add(btnExecuteTasks);
        actionButtonsPanel.add(btnExportCsv);

        JPanel rightBottomPanel = new JPanel(new BorderLayout(5, 5));
        rightBottomPanel.add(actionButtonsPanel, BorderLayout.NORTH);
        rightBottomPanel.add(logScroll, BorderLayout.CENTER);

        rightPanel.add(tableScroll, BorderLayout.CENTER);
        rightPanel.add(rightBottomPanel, BorderLayout.SOUTH);

        centerPanel.add(leftPanel);
        centerPanel.add(rightPanel);
        add(centerPanel, BorderLayout.CENTER);
        
        // --- EVENT LISTENERS ---
       robotTable.getSelectionModel().addListSelectionListener(event ->{
    	   if(!event.getValueIsAdjusting()) {
    		   int selectedRow=robotTable.getSelectedRow();
    		   if(selectedRow>=0) {
    			   int modelRow=robotTable.convertRowIndexToModel(selectedRow);
    			   txtId.setText(tableModel.getValueAt(modelRow, 0)!=null?tableModel.getValueAt(modelRow, 0).toString():"");
    			   txtId.setEditable(false);
    			   txtName.setText(tableModel.getValueAt(modelRow, 1)!=null?tableModel.getValueAt(modelRow, 1).toString():"");
    			   cmbType.setSelectedItem(tableModel.getValueAt(modelRow, 2)!=null?tableModel.getValueAt(modelRow, 2).toString():"");
    			   txtBattery.setText(tableModel.getValueAt(modelRow, 3)!=null?tableModel.getValueAt(modelRow, 3).toString():"");
    			   cmbStatus.setSelectedItem(tableModel.getValueAt(modelRow, 4)!=null?tableModel.getValueAt(modelRow, 4).toString():"");
    			   txtLocation.setText(tableModel.getValueAt(modelRow, 5)!=null?tableModel.getValueAt(modelRow, 5).toString():"");
    			   txtSpecificAttr.setText(tableModel.getValueAt(modelRow, 6)!=null?tableModel.getValueAt(modelRow, 6).toString():"");
    		   }
    	   }
       });
       
       
    // 💡 အောက်ခြေ Status Bar
       JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 3));
       statusBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(100, 100, 100)));

       JPanel ledDot = new JPanel() {
           @Override
           protected void paintComponent(Graphics g) {
               super.paintComponent(g);
               Graphics2D g2d = (Graphics2D) g.create();
               g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
               g2d.setColor(getBackground());
               g2d.fillOval(1, 2, 10, 10);
               g2d.dispose();
           }
       };
       ledDot.setPreferredSize(new Dimension(14, 14));
       ledDot.setOpaque(false);

       JLabel lblStatusText = new JLabel();
       lblStatusText.setFont(new Font("Segoe UI", Font.PLAIN, 11));

        // ⏱️ ၃ စက္ကန့်တစ်ကြိမ် Database ကို အလိုအလျောက် စစ်ဆေးမည့် Timer
        Timer dbCheckTimer=new Timer(3000,e->{
        	boolean isConnected=false;
        	try(Connection con=DatabaseConnection.getConnection()){
        		if(con!=null && !con.isClosed()) {
        			isConnected=true;
        		}
        		
        	}catch(SQLException ex) {
        		isConnected=false;
        	}
        	if(isConnected) {
        		ledDot.setBackground(new Color(40,180,99));
        		lblStatusText.setText("Database Connected | System Status: Normal | Role: Admin");
        		lblStatusText.setForeground(new Color(40,180,99));
        	}else {
        		ledDot.setBackground(new Color(231,76,60));
        		lblStatusText.setText("Database Disconnected | System Status: Error | Role: Admin");
        		lblStatusText.setForeground(new Color(231,76,60));
        	}
        	ledDot.repaint();
        });
         dbCheckTimer.start();
         statusBar.add(ledDot);
         statusBar.add(lblStatusText);
         add(statusBar,BorderLayout.SOUTH);
      
        // 1. ADD BUTTON ACTION
         btnAdd.addActionListener(e -> {
             try {
                 String id = txtId.getText().trim();
                 String name = txtName.getText().trim();
                 String type = cmbType.getSelectedItem().toString();
                 int battery = Integer.parseInt(txtBattery.getText().trim());
                 String status = cmbStatus.getSelectedItem().toString();
                 String location = txtLocation.getText().trim();
                 double specificAttr = Double.parseDouble(txtSpecificAttr.getText().trim());

                 if (id.isEmpty() || name.isEmpty() || location.isEmpty()) {
                     JOptionPane.showMessageDialog(this, "ID, Name, Location cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                     return;
                 }
                 if (battery < 0 || battery > 100) {
                     JOptionPane.showMessageDialog(this, "Battery level must be between 0 and 100!", "Invalid Battery", JOptionPane.ERROR_MESSAGE);
                     return;
                 }
                 if (specificAttr <= 0) {
                     JOptionPane.showMessageDialog(this, "Specific attribute value must be greater than 0!", "Invalid Value", JOptionPane.ERROR_MESSAGE);
                     return;
                 }

                 boolean dbSuccess = robotDAO.insertRobot(id, name, type, battery, status, location, specificAttr);
                 if (dbSuccess) {
                     Robot newRobot = createRobotInstance(id, name, type, battery, status, location, specificAttr);
                     controlCenter.addNewRobot(newRobot);

                     JOptionPane.showMessageDialog(this, "Robot added successfully!");
                     loadDataToTable();
                     clearForm();
                 } else {
                     JOptionPane.showMessageDialog(this, "Failed to add robot to Database (ID might already exist).", "Error", JOptionPane.ERROR_MESSAGE);
                 }
             } catch (NumberFormatException ex) {
                 JOptionPane.showMessageDialog(this, "Please fill in all fields correctly!", "Format Error", JOptionPane.ERROR_MESSAGE);
             }
         });
        // 2. UPDATE BUTTON ACTION
        btnUpdate.addActionListener(e -> {
            try {
                int selectedRow = robotTable.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(this, "Please select a robot from the table to update!", "No Selection", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                String id = txtId.getText().trim();
                String name = txtName.getText().trim();
                String type = cmbType.getSelectedItem().toString();
                int battery = Integer.parseInt(txtBattery.getText().trim());
                String status = cmbStatus.getSelectedItem().toString();
                String location = txtLocation.getText().trim();
                double specificAttr = Double.parseDouble(txtSpecificAttr.getText().trim());
                
                if (id.isEmpty() || name.isEmpty() || location.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "ID, Name, Location cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (battery < 0 || battery > 100) {
                    JOptionPane.showMessageDialog(this, "Battery level must be between 0 and 100!", "Invalid Battery", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (specificAttr <= 0) {
                    JOptionPane.showMessageDialog(this, "Specific attribute value must be greater than 0!", "Invalid Value", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                boolean dbSuccess = robotDAO.updateRobotInDB(id, name, type, battery, status, location, specificAttr);

                if (dbSuccess) {
                    boolean memorySuccess = controlCenter.updateRobot(id, name, type, battery, status, location, specificAttr);
                    if (memorySuccess) {
                        JOptionPane.showMessageDialog(this, "Robot updated successfully!");
                        loadDataToTable();
                        clearForm();
                    } else {
                        JOptionPane.showMessageDialog(this, "Database updated, but Memory update failed!", "Warning", JOptionPane.WARNING_MESSAGE);
                        loadDataToTable();
                        clearForm();
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update robot in Database.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please check your numeric input values!", "Format Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });

        // 3. DELETE BUTTON ACTION
        btnDelete.addActionListener(e -> {
            String id = txtId.getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please select a robot to delete!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete robot ID: " + id + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                boolean dbSuccess = robotDAO.deleteRobotFromDB(id);
                if (dbSuccess) {
                    boolean memorySuccess = controlCenter.deleteRobot(id);
                    if (memorySuccess) {
                        JOptionPane.showMessageDialog(this, "Robot deleted successfully!");
                        loadDataToTable();
                        clearForm();
                    } else {
                        JOptionPane.showMessageDialog(this, "Deleted from Database, but failed to remove from Memory!", "Warning", JOptionPane.WARNING_MESSAGE);
                        loadDataToTable();
                        clearForm();
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete robot from Database.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // 4. CLEAR BUTTON ACTION
        btnClear.addActionListener(e -> clearForm());

        // 5. EXECUTE TASKS BUTTON ACTION
        btnExecuteTasks.addActionListener(e -> {
            String logs = controlCenter.executeAllTasks();
            txtLogArea.setText(logs);
        });

        // 6. EXPORT TO CSV BUTTON ACTION
        btnExportCsv.addActionListener(e -> exportTableToCSV());
    }

    // KPI Card တည်ဆောက်သည့် ပုံစံခွက်
    private JPanel createKPICard(String title,JLabel valueLabel, Color bg) {
	   JPanel card=new JPanel(new BorderLayout(5,2));
	   card.setBackground(bg);
	   card.setBorder(BorderFactory.createEmptyBorder(8,12,8,12));
	   card.setCursor(new Cursor(Cursor.HAND_CURSOR));
	   
	   JLabel lblTitle=new JLabel(title);
	   lblTitle.setForeground(Color.WHITE);
	   lblTitle.setFont(new Font("Segoe UI",Font.BOLD,14));
	   
	   valueLabel.setForeground(Color.BLACK);
	   valueLabel.setFont(new Font("Segoe UI",Font.BOLD,20));
	   valueLabel.setHorizontalAlignment(JLabel.RIGHT);
	   card.add(lblTitle,BorderLayout.WEST);
	   card.add(valueLabel,BorderLayout.EAST);
	   return card;
	   
	   
   }
    private void applyFilters() {
    	   tableModel.setRowCount(0);
    	   String searchText=txtSearch.getText().trim().toLowerCase();
    	   String searchType=cmbFilterType.getSelectedItem()!=null ? cmbFilterType.getSelectedItem().toString():"All Types";
    	   
    	   List<Robot> allRobot=controlCenter.getAllRobot();
    	   if(allRobot == null) {
    		   updateKPICalculations();
    		   return;
    	   }
    	   
    	   for(Robot r:allRobot) {
    		   if(r == null) continue;
    		   
    		   String id=r.getId() != null ? r.getId():"";
    		   String name=r.getName() != null ? r.getName():"";
    		   
    		   double specificAttr=0.0;
    		   String type="";
    		   
    		   if(r instanceof TransportAGV) {
    			   specificAttr=((TransportAGV) r).getLoadCapacity();
    			   type="Transport AGV";
    		   }
    		   else if(r instanceof WeldingArm) {
    			   specificAttr=((WeldingArm) r).getMaxTemperature();
    			   type="Welding Arm";
    		   }
    		   else if(r instanceof InspectionRobot) {
    			   specificAttr=((InspectionRobot) r).getCameraResolution();
    			   type="Inspection Robot";
    		   }
    		   else if(r instanceof PickAndPlaceRobot) {
    			   specificAttr=((PickAndPlaceRobot) r).getPrecisionLevel();
    			   type="Pick And Place Robot";
    		   }
    		   boolean matchesID=searchText.isEmpty() || id.toLowerCase().startsWith(searchText);
    		   boolean matchesType="All Types".equals(searchType) || searchType.equalsIgnoreCase(type);
    		   
    		   if(matchesID && matchesType) {
    			   tableModel.addRow(new Object[] {
    					   id,
    		    			  name,
    		    			  type,
    		    			  r.getBatteryLevel(),
    		    			  r.getStatus(),
    		    			  r.getLocation(),
    		    			  specificAttr	   
    			   });
    			  
    			   
    			   
    		   }
    	   }
    	  
    	
    }
    // Status အလိုက် ဇယားကို စစ်ထုတ်ပေးမည့် Quick Filter
    private void filterTableByStatus(String status) {
    	   TableRowSorter<DefaultTableModel>sorter=
    			   (TableRowSorter<DefaultTableModel>) robotTable.getRowSorter();
    	   
    	 
    	   if(status==null || status.trim().isEmpty()) {
    		   
    		   sorter.setRowFilter(null);
    	   }else {
    		   sorter.setRowFilter(RowFilter.regexFilter(status, Col_STATUS));
    	   }
    }

 // ဇယားထဲက ဒေတာများကို တွက်ချက်ပြီး KPI ကတ်ပြားများကို အပ်ဒိတ်လုပ်ပေးခြင်း
    private void updateKPICalculations() {
 	   int totalCount=tableModel.getRowCount();
 	   int activeCount=0;
 	   int chargingCount=0;
 	   int totalBattery=0;
 	   for(int i=0;i<totalCount;i++) {
 		   String status=tableModel.getValueAt(i,4)!=null?tableModel.getValueAt(i,4).toString():"";
 		   if(status.equalsIgnoreCase("Active"))activeCount++;
 		   if(status.equalsIgnoreCase("Charging"))chargingCount++;
 		  
 		 try{
 			 int bat=Integer.parseInt(tableModel.getValueAt(i,3)!=null?tableModel.getValueAt(i, 3).toString():"0");
 			 totalBattery+=bat;
 		 }catch(Exception e) {
 			 e.printStackTrace();
 		 }
 		 
 	   }
 	   int avgBattery=totalCount>0?(totalBattery/totalCount):0;
 	   if(lblTotalVal!=null)
 		   lblTotalVal.setText(String.valueOf(totalCount));
 	   if(lblActiveVal!=null)
 		   lblActiveVal.setText(String.valueOf(activeCount));
 	   if(lblChargingVal!=null)
 		   lblChargingVal.setText(String.valueOf(chargingCount));
 	   if(lblBatteryVal!=null)
 		   lblBatteryVal.setText(String.valueOf(avgBattery)+"%");
 	  
    }

    // CSV ဖိုင်ထုတ်ယူပေးမည့် Method
    private void exportTableToCSV() {
      	JFileChooser fileChooser=new JFileChooser();
    	    fileChooser.setDialogTitle("Save Robot Data as CSV");
    	    int userSelection=fileChooser.showSaveDialog(this);
    	    
    	    if(userSelection==JFileChooser.APPROVE_OPTION) {
    	    	  File fileToSave=fileChooser.getSelectedFile();
    	    	  if(!fileToSave.getAbsolutePath().endsWith(".csv")) {
    	    		  fileToSave=new File(fileToSave.getAbsolutePath()+".csv");
    	    	  }
    	    	  try(FileWriter writer=new FileWriter(fileToSave)){
    	    		  for(int i=0;i<tableModel.getColumnCount();i++) {
    	    			  writer.write(tableModel.getColumnName(i)+(i==tableModel.getColumnCount()-1?"":","));
    	    		  }
    	    		  writer.write("\n");
    	    		  
    	    		  for(int i=0;i<tableModel.getRowCount();i++) {
    	    			  for(int j=0;j<tableModel.getColumnCount();j++) {
    	    				  Object val=tableModel.getValueAt(i, j);
    	    				  writer.write((val!=null?val.toString():"")+(j==tableModel.getColumnCount()-1?"":","));
    	    			  }
    	    			   writer.write("\n");
    	    			 } 
    	    		 JOptionPane.showMessageDialog(this, "Data successfully exported to CSV!","Success",JOptionPane.INFORMATION_MESSAGE);
    	    	  }catch(Exception ex) {
    	    		  JOptionPane.showMessageDialog(this, "Error exporting to CSV: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
    	    	  }
    	    }
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, int row, String label, JComponent comp) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.3;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        panel.add(comp, gbc);
    }

    private JButton createStyledButton(String title,Color bg) {
    	    JButton btn=new JButton(title) {

				@Override
				protected void paintComponent(Graphics g) {
					Graphics2D g2=(Graphics2D) g.create();
					g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
					
					if(getModel().isPressed()) {
						g2.setColor(new Color(
						 Math.min(255,(int)(bg.getRed()*1.2)),
						 Math.min(255,(int)(bg.getGreen()*1.2)),
						 Math.min(255,(int)(bg.getBlue()*1.2))
								));
						
					}else {
						g2.setColor(bg);
					}
					g2.fillRoundRect(0, 0, getWidth()-1,getHeight()-1, 12, 12);
					g2.setColor(bg.darker());
					g2.drawRoundRect(0, 0,getWidth()-1,getHeight()-1, 12, 12 );
					g2.dispose();
					super.paintComponent(g);
				}
    	    	
    	    	
    	          };
    	                btn.setOpaque(false);
    	                btn.setContentAreaFilled(false);
    	                btn.setBorderPainted(false);
    	                btn.setFocusPainted(false);
    	                btn.setForeground(Color.BLACK);
    	                btn.setFont(new Font("Segoe UI",Font.BOLD,12));
    	                btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    	                
    	                return btn;
    }
    private Robot createRobotInstance(String id, String name, String type, int battery, String status, String location, double attr) {
        if (type.equalsIgnoreCase("Transport AGV")) {
            return new TransportAGV(id, name, battery, status, location, attr);
        } else if (type.equalsIgnoreCase("Welding Arm")) {
            return new WeldingArm(id, name, battery, status, location, attr);
        } else if (type.equalsIgnoreCase("Inspection Robot")) {
            return new InspectionRobot(id, name, battery, status, location, attr);
        } else if (type.equalsIgnoreCase("Pick And Place Robot")) {
            return new PickAndPlaceRobot(id, name, battery, status, location, attr);
        }
        return null;
    }

    // 💡 Memory နှင့် Database ဒေတာများ မရောထွေးစေရန် ဤနေရာတွင် controlCenter ကို အသစ်ပြန်လည် ချိန်ညှိထားသည်
    private void loadDataToSystemAndTable() {
        tableModel.setRowCount(0);
        controlCenter = new RobotControlCenter(); // Reset memory to match DB accurately
        List<Robot> dbRobots = robotDAO.getAllRobotsFromDB();
        
        if (dbRobots != null) {
            for (Robot r : dbRobots) {
                controlCenter.addNewRobot(r);

                double specificAttr = 0.0;
                String typeStr = "";
                if (r instanceof TransportAGV) {
                    typeStr = "Transport AGV";
                    specificAttr = ((TransportAGV) r).getLoadCapacity();
                } else if (r instanceof WeldingArm) {
                    typeStr = "Welding Arm";
                    specificAttr = ((WeldingArm) r).getMaxTemperature();
                } else if (r instanceof InspectionRobot) {
                    typeStr = "Inspection Robot";
                    specificAttr = ((InspectionRobot) r).getCameraResolution();
                } else if (r instanceof PickAndPlaceRobot) {
                    typeStr = "Pick And Place Robot";
                    specificAttr = ((PickAndPlaceRobot) r).getPrecisionLevel();
                }

                Object[] rowData = {r.getId(), r.getName(), typeStr, r.getBatteryLevel(), r.getStatus(), r.getLocation(), specificAttr};
                tableModel.addRow(rowData);
            }
        }
        updateKPICalculations();
    }

    private void loadDataToTable() {
        tableModel.setRowCount(0);
        List<Robot> robots = controlCenter.getAllRobot();
        for (Robot r : robots) {
            double specificAttr = 0.0;
            String typeStr = "";
            if (r instanceof TransportAGV) {
                typeStr = "Transport AGV";
                specificAttr = ((TransportAGV) r).getLoadCapacity();
            } else if (r instanceof WeldingArm) {
                typeStr = "Welding Arm";
                specificAttr = ((WeldingArm) r).getMaxTemperature();
            } else if (r instanceof InspectionRobot) {
                typeStr = "Inspection Robot";
                specificAttr = ((InspectionRobot) r).getCameraResolution();
            } else if (r instanceof PickAndPlaceRobot) {
                typeStr = "Pick And Place Robot";
                specificAttr = ((PickAndPlaceRobot) r).getPrecisionLevel();
            }

            Object[] rowData = {r.getId(), r.getName(), typeStr, r.getBatteryLevel(), r.getStatus(), r.getLocation(), specificAttr};
            tableModel.addRow(rowData);
        }
        updateKPICalculations();
    }

    private void clearForm() {
        txtId.setText("");
        txtName.setText("");
        txtBattery.setText("");
        txtLocation.setText("");
        txtSpecificAttr.setText("");
        txtId.setEditable(true);
        cmbType.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
        robotTable.clearSelection();
    }
    public static void main(String[] args) {
    	try {
    		UIManager.put("Accent.color", new Color(200,230,0));
    		FlatMacLightLaf.setup();
    		
    	}catch(Exception ex) {
    		System.err.println("Failed to initialize laF");
    	}
    	EventQueue.invokeLater(new Runnable() {

			@Override
			public void run() {
				try {
				RobotDashboard frame=new RobotDashboard();
				frame.setVisible(true);
				}catch(Exception e) {
					e.printStackTrace();
				}
			}
    		
    	});
    }

  
}