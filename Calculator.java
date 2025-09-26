import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JToggleButton;
import javax.swing.border.Border;

public class Calculator extends JFrame implements ActionListener {
	JLabel label = new JLabel();
	JPanel tpanel = new JPanel();
	JToggleButton switch_button = new JToggleButton(); 
	Border border = BorderFactory.createLineBorder(Color.BLUE, 7);
	Border tborder = BorderFactory.createLineBorder(Color.red, 7);
	JButton button [] = new JButton[18];
	JPanel bpanel = new JPanel();
	double a = 0, b = 0, result = 0;
	char operator;

	Calculator() {
		label.setText(" ");
		label.setFont(new Font("Times new roman", Font.BOLD, 33));
		label.setForeground(Color.white);
		label.setVisible(true);

		tpanel.setLayout(new BorderLayout());
		tpanel.setBounds(0, 0, 800, 200);
		tpanel.add(label);
		tpanel.setBackground(Color.black);
		tpanel.setForeground(Color.white);
		tpanel.setBorder(tborder);

		bpanel.setVisible(true);
		bpanel.setLayout(new GridLayout(3, 3));
		bpanel.setBackground(new Color(150, 150, 150));
		bpanel.setBorder(border);

		for (int i = 0; i < button.length; i++) {
			button[i] = new JButton();
			bpanel.add(button[i]);
			button[i].setFont(new Font("Times New Roman", Font.BOLD, 50));
			button[i].setFocusable(false);
			button[i].setBackground(new Color(0, 0, 0));
			button[i].setForeground(Color.white);
			button[i].addActionListener(this);
		}
		for (int i = 0; i < 8; i++) {
			button[i].setText(String.valueOf(i + 1));
		} 
		button[8].setText("9");
		button[9].setText("0");
		button[10].setText("+");
		button[11].setText("-");
		button[12].setText("x");
		button[13].setText("/");
		button[14].setText("cl");
		button[15].setText("=");
		button[16].setText(".");
		button[17].setText("Del");
		button[14].setFont(new Font("Times New Roman", Font.BOLD, 40));
		button[14].setForeground(Color.red);
		button[14].setBackground(Color.white);

		button[15].setFont(new Font("Times New Roman", Font.BOLD, 40));
		button[15].setForeground(Color.blue);
		button[15].setBackground(Color.white);

		button[16].setFont(new Font("Times New Roman", Font.BOLD, 40));
		button[16].setForeground(Color.blue);
		button[16].setBackground(Color.white);

		button[17].setFont(new Font("Times New Roman", Font.BOLD, 20));
		button[17].setForeground(Color.white);
		button[17].setBackground(Color.red);

		button[10].setBackground(new Color(255, 165, 0));
		button[11].setBackground(new Color(255, 165, 0));
		button[12].setBackground(new Color(255, 165, 0));
		button[13].setBackground(new Color(255, 165, 0));
		ImageIcon image = new ImageIcon("mypic.jpeg");

		switch_button.setFont(new Font("Times new Roman", Font.BOLD, 20));
		switch_button.setFocusable(false);
		switch_button.setForeground(Color.white);
		switch_button.setBackground(Color.white);
		switch_button.setText("off");
		switch_button.addActionListener(this);
		switch_button.setBackground(Color.black);

		this.setTitle("Calculator");
		this.setVisible(true);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setSize(420, 420);
		this.setIconImage(image.getImage());

		this.add(bpanel);
		this.add(tpanel, BorderLayout.NORTH);
		this.add(switch_button, BorderLayout.SOUTH);
	}


	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == switch_button) {
			if(switch_button.getText() == "off") {
				for(int i = 0; i < button.length; i++) {
					button[i].setEnabled(false);
				}
				switch_button.setText("on");
			}
			else if(switch_button.getText()=="on") {
				for(int i = 0; i < button.length; i++) {
					button[i].setEnabled(true);
				}
				switch_button.setText("off");
			}
		}


		if (e.getSource() == button[0]) {
			label.setText(label.getText() + String.valueOf(0 + 1));
		}
		if (e.getSource() == button[1]) {
			label.setText(label.getText() + String.valueOf(1 + 1));
		}
		if (e.getSource() == button[2]) {
			label.setText(label.getText() + String.valueOf(2 + 1));
		}
		if (e.getSource() == button[3]) {
			label.setText(label.getText() + String.valueOf(3 + 1));
		}
		if (e.getSource() == button[4]) {
			label.setText(label.getText() + String.valueOf(4 + 1));
		}
		if (e.getSource() == button[5]) {
			label.setText(label.getText() + String.valueOf(5 + 1));
		}
		if (e.getSource() == button[6]) {
			label.setText(label.getText() + String.valueOf(6 + 1));
		}
		if (e.getSource() == button[7]) {
			label.setText(label.getText() + String.valueOf(7 + 1));
		}
		if (e.getSource() == button[8]) {
			label.setText(label.getText() + String.valueOf(8 + 1));
		}

		if (e.getSource() == button[9]) {
			label.setText(label.getText() + button[9].getText());
		}
		if (e.getSource() == button[16]) {
			label.setText(label.getText() + button[16].getText());
		}
		if (e.getSource() == button[14]) {
			label.setText(" ");
		}
		if (e.getSource() == button[10]) {
			a = Double.parseDouble(label.getText());
			operator = '+';
			label.setText(" ");
		}
		if (e.getSource() == button[11]) {
			a = Double.parseDouble(label.getText());
			operator = '-';
			label.setText(" ");
		}
		if (e.getSource() == button[12]) {
			a = Double.parseDouble(label.getText());
			operator = '*';
			label.setText(" ");
		}
		if (e.getSource() == button[13]) {
			a = Double.parseDouble(label.getText());
			operator = '/';
			label.setText(" ");
		}
		if (e.getSource() == button[15]) {
			b = Double.parseDouble(label.getText());
			switch (operator) {
			case '+':
				result = a + b;
				break;
			case '-':
				result = a - b;
				break;
			case '*':
				result = a * b;
				break;
			case '/':
				result = a / b;
				break;
			}
			label.setText(String.valueOf(result));
			a = result;
		}
		if (e.getSource() == button[17]) {
			String text = label.getText();

			if (!text.isEmpty()) {
				label.setText(text.substring(0, text.length()-1));
			}
		}
	}

	public static void main(String[] args) {
		new Calculator();
	}
}
