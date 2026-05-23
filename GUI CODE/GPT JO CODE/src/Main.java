import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

class Main implements ActionListener {
    JFrame frame;
    JPanel panel;
    Map<String, Map<String, String>> bookDatabase; // Database to store book information

    Main() {
        frame = new JFrame();
        frame.setVisible(true);
        frame.setSize(1080, 720);
        frame.setTitle("Books For You");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        ImageIcon logo = new ImageIcon("Logo For The Software");
        frame.setIconImage(logo.getImage());
        frame.getContentPane().setBackground(new Color(100, 100, 250));

        panel = new JPanel();
        panel.setLayout(new BorderLayout());
        frame.add(panel);

        // Initialize the book database
        initializeDatabase();

        showInitialQuestion();
    }

    void initializeDatabase() {
        bookDatabase = new HashMap<>();

        // Sample data for Fiction category
        Map<String, String> fictionBooks = new HashMap<>();
        fictionBooks.put("Adventure", "Book 1 (Adventure)");
        fictionBooks.put("Mystery", "Book 2 (Mystery)");
        fictionBooks.put("Horror", "Book 3 (Horror)");
        bookDatabase.put("Fiction", fictionBooks);

        // Sample data for Story Teller category
        Map<String, String> storyTellerBooks = new HashMap<>();
        storyTellerBooks.put("Short Story", "Book 4 (Short Story)");
        storyTellerBooks.put("Illustrators", "Book 5 (Illustrators)");
        storyTellerBooks.put("Novels", "Book 6 (Novels)");
        bookDatabase.put("Story Teller", storyTellerBooks);
    }

    void showInitialQuestion() {
        panel.removeAll();

        JLabel questionLabel = new JLabel("Which type of book do you want to read?");
        questionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(questionLabel, BorderLayout.NORTH);

        JButton fictionButton = new JButton("Fiction");
        JButton storyTellerButton = new JButton("Story Teller");

        fictionButton.setBackground(Color.PINK);
        storyTellerButton.setBackground(Color.YELLOW);

        fictionButton.addActionListener(this);
        storyTellerButton.addActionListener(this);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 2));
        buttonPanel.add(fictionButton);
        buttonPanel.add(storyTellerButton);

        panel.add(buttonPanel, BorderLayout.CENTER);

        panel.revalidate();
        panel.repaint();
    }

    void showSubCategoryOptions(String category) {
        panel.removeAll();

        JLabel questionLabel = new JLabel("Which type of " + category + " do you want to read?");
        questionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(questionLabel, BorderLayout.NORTH);

        Map<String, String> subCategoryBooks = bookDatabase.get(category);
        for (String subCategory : subCategoryBooks.keySet()) {
            JButton subCategoryButton = new JButton(subCategory);
            subCategoryButton.setBackground(Color.WHITE);
            subCategoryButton.addActionListener(this);
            panel.add(subCategoryButton, BorderLayout.CENTER);
        }

        panel.revalidate();
        panel.repaint();
    }

    void showBooks(String category, String subcategory) {
        panel.removeAll();

        JLabel messageLabel = new JLabel("These books suit the best to your recommendations");
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(messageLabel, BorderLayout.NORTH);

        Map<String, String> books = bookDatabase.get(category);
        String bookTitle = books.get(subcategory);

        JLabel bookLabel = new JLabel(bookTitle);
        bookLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(bookLabel, BorderLayout.CENTER);

        panel.revalidate();
        panel.repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String actionCommand = e.getActionCommand();
        if (bookDatabase.containsKey(actionCommand)) {
            showSubCategoryOptions(actionCommand);
        } else {
            String category = "";
            for (String key : bookDatabase.keySet()) {
                if (bookDatabase.get(key).containsKey(actionCommand)) {
                    category = key;
                    break;
                }
            }
            showBooks(category, actionCommand);
        }
    }

    public static void main(String[] args) {
        new Main();
    }
}
