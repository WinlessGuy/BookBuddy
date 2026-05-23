import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

 class ButtonPanelExample implements ActionListener {
    JFrame frame;
    JPanel panel;

    ButtonPanelExample() {
        frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        panel = new JPanel();
        panel.setLayout(new GridLayout(1,3 )); // Setting layout to GridLayout with 1 row and 3 columns
        frame.add(panel);

        JButton button1 = new JButton("Button 1");
        JButton button2 = new JButton("Button 2");
        JButton button3 = new JButton("Button 3");

        button1.addActionListener(this);
        button2.addActionListener(this);
        button3.addActionListener(this);

        panel.add(button1);
        panel.add(button2);
        panel.add(button3);

        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        JOptionPane.showMessageDialog(frame, "You clicked: " + command);
    }

    public static void main(String[] args) {
        new ButtonPanelExample();
    }
}
