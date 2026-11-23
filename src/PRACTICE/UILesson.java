package PRACTICE;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class UILesson extends JFrame implements ActionListener {
	File f=new File("Login.txt");
	JPanel panel;
	JLabel lb1,lb2;
	JButton btWrite,btRead;
	JTextField txt1,txt2;
	public UILesson() {
		setTitle("UserLogin From");
		setSize(300,300);
		setLocation(39,39);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		panel =new JPanel();
		add(panel);
		panel.setLayout(new GridLayout(3,2));
		
		
		lb1=new JLabel("Enter Email");
		panel.add(lb1);
		txt1=new JTextField();
		panel.add(txt1);
		
		lb2=new JLabel("Enter Password");
		panel.add(lb2);
		txt2=new JTextField();
		panel.add(txt2);
		
		btWrite=new JButton("Write");
		panel.add(btWrite);
		btWrite.addActionListener(this);
		
		btRead=new JButton("Read");
		panel.add(btRead);
		btRead.addActionListener(this);
		
		
		
		
		
		
	}

	public static void main(String[] args) {
		UILesson ui=new UILesson();
		ui.setVisible(true);

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource().equals(btWrite)) {
			write();
		}
		if(e.getSource().equals(btRead)) {
		
			try {
				read();
			} catch (IOException e1) {
				
				e1.printStackTrace();
			}
		}
	}

	private void write() {
		String email=txt1.getText();
		String password=txt2.getText();
		if(email.contains("@gmail")) {
			if(password.length()>8) {
				
				
				try {
					FileWriter fw = new FileWriter(f);
					PrintWriter pw=new PrintWriter(fw);
					pw.println("Email :"+email+"\nPassword :"+password);
					pw.close();
					JOptionPane.showMessageDialog(btWrite, "Successfully write");
				} catch (IOException e1) {
					
					e1.printStackTrace();
				}
				
				
			}else {
				JOptionPane.showMessageDialog(btWrite, "Password must be 8+ characters.");
				
			}
			
			
		}else {
			JOptionPane.showMessageDialog(btWrite, "Invalid email");
		}
	}
		
	

	private void read() throws IOException {
		FileReader fr=new FileReader(f);
		BufferedReader bf=new BufferedReader(fr);
		String result="";
		StringBuilder sb=new StringBuilder();
		while((result=bf.readLine())!=null) {
			sb.append(result).append("\n");
		}
		bf.close();
		JOptionPane.showMessageDialog(btRead, sb.toString());
		
	}

}
