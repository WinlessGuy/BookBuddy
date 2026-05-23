import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.plaf.nimbus.State;
import java.sql.Connection;
import java.sql.*;


class Main implements ActionListener {
    JFrame frame;
    JPanel panel;

    Main() {
        // Initialize JFrame
        frame = new JFrame();
        frame.setVisible(true);
        frame.setSize(1080, 720);
        frame.setTitle("Books For You");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        ImageIcon logo = new ImageIcon("Logo For The Software");
        frame.setIconImage(logo.getImage());
        frame.getContentPane().setBackground(new Color(100, 100, 250));

        // Initialize JPanel
        panel = new JPanel();
        panel.setLayout(new BorderLayout());
        frame.add(panel);

        // Display initial question
        showInitialQuestion();
    }

    // Method to display initial question and buttons
    void showInitialQuestion() {
        panel.removeAll();

        // Add JLabel to display the question
        JLabel questionLabel = new JLabel("Which type of book do you want to read?");
        questionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(questionLabel, BorderLayout.NORTH); // Add the label to the top..Created a panel for the question and then the label is the question
                                                      //The question will be on the top

        // Create buttons for book types
        JButton fictionButton = new JButton("Fiction");
        JButton storyTellerButton = new JButton("Story Teller");
        JButton selfHelpButton = new JButton("Self Help");

        // Set background color for buttons
        fictionButton.setBackground(Color.PINK);
        storyTellerButton.setBackground(Color.YELLOW);
        selfHelpButton.setBackground(Color.CYAN);

        // Add ActionListeners to the buttons
        fictionButton.addActionListener(this);
        storyTellerButton.addActionListener(this);
        selfHelpButton.addActionListener(this);

        // Create panel to hold buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 3));//THis is responsible for the alignment of your buttons..One row and three buttons
        buttonPanel.add(fictionButton);//Button Pannel is just like a box in which other components are kept
        buttonPanel.add(storyTellerButton);
        buttonPanel.add(selfHelpButton);

        panel.add(buttonPanel, BorderLayout.CENTER);

        panel.revalidate();
        panel.repaint();
    }

    // Method to display options for fiction books
    void showFictionOptions() {
        panel.removeAll();

        // Add JLabel to display the question
        JLabel questionLabel = new JLabel("Which type of fiction do you want to read?");
        questionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(questionLabel, BorderLayout.NORTH); // Add the label to the top

        // Create buttons for fiction genres
        JButton adventureButton = new JButton("Adventure");
        JButton mysteryButton = new JButton("Mystery");
        JButton horrorButton = new JButton("Horror");

        // Set background color for buttons
        adventureButton.setBackground(Color.ORANGE);
        mysteryButton.setBackground(Color.YELLOW);
        horrorButton.setBackground(Color.PINK);

        // Add ActionListeners to the buttons
        // (You'll implement their functionality later)

        // Create panel to hold buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 3));
        buttonPanel.add(adventureButton);//Created a panel and then added the buttons on that panel
        buttonPanel.add(mysteryButton);
        buttonPanel.add(horrorButton);

        panel.add(buttonPanel, BorderLayout.CENTER);

        panel.revalidate();
        panel.repaint();
    }

    // Method to display options for self help books
    void showSelfHelpOptions() {
        panel.removeAll();

        // Add JLabel to display the question
        JLabel questionLabel = new JLabel("Which type of self help book do you want to read?");
        questionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(questionLabel, BorderLayout.NORTH); // Add the label to the top

        // Create buttons for self help categories
        JButton careerDevelopmentButton = new JButton("Career Development and Success");
        JButton creativityInnovationButton = new JButton("Creativity and Innovation");
        JButton happinessPsychologyButton = new JButton("Happiness and Positive Psychology");

        // Set background color for buttons
        careerDevelopmentButton.setBackground(Color.LIGHT_GRAY);
        creativityInnovationButton.setBackground(Color.WHITE);
        happinessPsychologyButton.setBackground(Color.LIGHT_GRAY);

        // Add ActionListeners to the buttons
        // (You'll implement their functionality later)

        // Create panel to hold buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 3));
        buttonPanel.add(careerDevelopmentButton);
        buttonPanel.add(creativityInnovationButton);
        buttonPanel.add(happinessPsychologyButton);

        panel.add(buttonPanel, BorderLayout.CENTER);

        panel.revalidate();
        panel.repaint();
    }

    // Method to display options for story teller books
    void showStoryTellerOptions() {
        panel.removeAll();

        // Add JLabel to display the question
        JLabel questionLabel = new JLabel("Which type of Story Teller book do you want to read?");
        questionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(questionLabel, BorderLayout.NORTH); // Add the label to the top

        // Create buttons for story teller categories
        JButton novelButton = new JButton("Novels");
        novelButton.setBackground(Color.YELLOW);
        JButton shortStoryButton = new JButton("Short Story");
        shortStoryButton.setBackground(Color.CYAN);
        JButton illustratorButton = new JButton("Illustrators");
        illustratorButton.setBackground(Color.PINK);
        // Add ActionListeners to the buttons
        // (You'll implement their functionality later)

        // Create panel to hold buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 3));
        buttonPanel.add(novelButton);
        buttonPanel.add(shortStoryButton);
        buttonPanel.add(illustratorButton);

        panel.add(buttonPanel, BorderLayout.CENTER);//Need to understand this one

        panel.revalidate();
        panel.repaint();
    }

    // ActionListener for button clicks
    @Override
    public void actionPerformed(ActionEvent e){
        String actionCommand = e.getActionCommand();
        switch (actionCommand) {
            case "Fiction":
                showFictionOptions();
                break;
            case "Self Help":
                showSelfHelpOptions();
                break;
            case "Story Teller":
                showStoryTellerOptions();
                break;
            // Implement actions for other buttons similarly
        }
    }

    public static void main(String[] args) {

        try{
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/books", "root", "1324");
            Statement statement = connection.createStatement();
            ResultSet resultset = statement.executeQuery("select * from `books for you`");

            System.out.println("Books ");
            while (resultset.next()) {

                System.out.println(resultset.getString("Book Name"));

            }
        }
        catch(Exception e){
            e.printStackTrace();
        }

        new Main();
    }
}





//backup code
/*
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class Main implements ActionListener {
    JFrame frame;
    JPanel panel;

    Main() {
        frame = new JFrame();
        frame.setVisible(true);
        frame.setSize(1080, 720);
        frame.setTitle("Books For You");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        ImageIcon logo = new ImageIcon("Logo For The Software");
        frame.setIconImage(logo.getImage());
        // frame.setIconImage(logo.getImage());
        frame.getContentPane().setBackground(new Color(100, 100, 250));

        panel = new JPanel();
        panel.setLayout(new BorderLayout());
        frame.add(panel);

        showInitialQuestion();
    }

    void showInitialQuestion() {
        panel.removeAll();

        // Add JLabel to display the question
        JLabel questionLabel = new JLabel("Which type of book do you want to read?");
        questionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(questionLabel, BorderLayout.NORTH); // Add the label to the top

        // Create the buttons
        JButton fictionButton = new JButton("Fiction");
        fictionButton.setBackground(Color.PINK);
        JButton storyTellerButton = new JButton("Story Teller");
        storyTellerButton.setBackground(Color.YELLOW);
        JButton selfHelpButton = new JButton("Self Help");
        selfHelpButton.setBackground(Color.CYAN);

        // Add ActionListeners to the buttons
        fictionButton.addActionListener(this);
        storyTellerButton.addActionListener(this);
        selfHelpButton.addActionListener(this);

        // Create panel to hold buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 3));
        buttonPanel.add(fictionButton);
        buttonPanel.add(storyTellerButton);
        buttonPanel.add(selfHelpButton);

        panel.add(buttonPanel, BorderLayout.CENTER);

        panel.revalidate();
        panel.repaint();
    }

    void showFictionOptions() {
        panel.removeAll();

        // Add JLabel to display the question
        JLabel questionLabel = new JLabel("Which type of fiction do you want to read?");
        questionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(questionLabel, BorderLayout.NORTH); // Add the label to the top

        // Create the buttons
        JButton adventureButton = new JButton("Adventure");
        adventureButton.setBackground(Color.ORANGE);
        JButton mysteryButton = new JButton("Mystery");
        mysteryButton.setBackground(Color.yellow);
        JButton horrorButton = new JButton("Horror");
        horrorButton.setBackground(Color.GRAY);

        // Add ActionListeners to the buttons
        // (You'll implement their functionality later)

        // Create panel to hold buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 3));
        buttonPanel.add(adventureButton);
        buttonPanel.add(mysteryButton);
        buttonPanel.add(horrorButton);

        panel.add(buttonPanel, BorderLayout.CENTER);

        panel.revalidate();
        panel.repaint();
    }

    void showSelfHelpOptions() {
        panel.removeAll();

        // Add JLabel to display the question
        JLabel questionLabel = new JLabel("Which type of self help book do you want to read?");
        questionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(questionLabel, BorderLayout.NORTH); // Add the label to the top

        // Create the buttons
        JButton careerDevelopmentButton = new JButton("Career Development and Success");
        careerDevelopmentButton.setBackground(Color.LIGHT_GRAY);
        JButton creativityInnovationButton = new JButton("Creativity and Innovation");
        creativityInnovationButton.setBackground(Color.WHITE);
        JButton happinessPsychologyButton = new JButton("Happiness and Positive Psychology");
        happinessPsychologyButton.setBackground(Color.lightGray);
        // Add ActionListeners to the buttons
        // (You'll implement their functionality later)

        // Create panel to hold buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 3));
        buttonPanel.add(careerDevelopmentButton);
        buttonPanel.add(creativityInnovationButton);
        buttonPanel.add(happinessPsychologyButton);

        panel.add(buttonPanel, BorderLayout.CENTER);

        panel.revalidate();
        panel.repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String actionCommand = e.getActionCommand();
        switch (actionCommand) {
            case "Fiction":
                showFictionOptions();
                break;
            case "Self Help":
                showSelfHelpOptions();
                break;
            // Implement actions for other buttons similarly
        }
    }

    public static void main(String[] args) {
        new Main();
    }
}




/*

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/*
class LogIn{
    public String name;
    public String password;
}

 */
/*
class Main implements ActionListener {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setVisible(true);
        frame.setSize(1080, 720);
        frame.setTitle("Books For You");
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        frame.setResizable(false);
        ImageIcon logo = new ImageIcon("104 natho thay.png");
        frame.setIconImage(logo.getImage());
        frame.getContentPane().setBackground(new Color(100, 100, 250));

        // Add JLabel to display the question
        JLabel questionLabel = new JLabel("Do you like reading fictional books?");
        questionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        frame.add(questionLabel, BorderLayout.NORTH); // Add the label to the top

        // Create the button labeled "Yes"
        JButton button = new JButton("Yes");
        button.setBounds(90, 100, 180, 100);
        frame.add(button, BorderLayout.CENTER); // Add the button to the center

        // Adding ActionListener to the button
        button.addActionListener(new Main());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Define actions to be performed when the button is clicked
        if (e.getActionCommand().equals("Yes")) {
            System.out.println("Yes");
        }
    }
}

*/