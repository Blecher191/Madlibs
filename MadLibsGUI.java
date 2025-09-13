package MadLibs;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
public class MadLibsGUI extends JFrame {
    private final StoryLibrary storyLibrary;
    private Story currentStory;
    private List<JTextField> inputFields;

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JPanel inputPanel;
    private JPanel storyPanel;
    private JLabel storyTitleLabel;
    private JLabel storyContentLabel;

    public MadLibsGUI(){
        this.storyLibrary = new StoryLibrary();
        this.inputFields = new ArrayList<>();

        setTitle("Mad Libs Story Generator ");
        setSize(500,700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        createInputPanel();
        createStoryPanel();

        mainPanel.add(inputPanel, "input");
        mainPanel.add(storyPanel, "story");

        add(mainPanel);

        startNewGame();
    }
    private void createInputPanel(){
        inputPanel = new JPanel();
    }
    private void createStoryPanel(){
        storyPanel = new JPanel(new BorderLayout(10,10));
        storyPanel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        storyTitleLabel = new JLabel("Story Title", SwingConstants.CENTER);
        storyTitleLabel.setFont(new Font("Serif", Font.BOLD, 24));

        storyContentLabel = new JLabel("Your story will appear here.", SwingConstants.CENTER);
        storyContentLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        JScrollPane scrollPane = new JScrollPane(storyContentLabel);
        scrollPane.setBorder(null);

        JButton playAgainButton = new JButton("Play Again");
        playAgainButton.setFont(new Font("Serif", Font.BOLD, 16));
        playAgainButton.addActionListener(e -> startNewGame());

        storyPanel.add(storyTitleLabel, BorderLayout.NORTH);
        storyPanel.add(scrollPane, BorderLayout.CENTER);
        storyPanel.add(playAgainButton, BorderLayout.SOUTH);
    }
    private void startNewGame(){
        currentStory = storyLibrary.getRandomStory();
        if(currentStory == null){
            JOptionPane.showMessageDialog(null, "There is no story to play!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        inputPanel.removeAll();
        inputFields.clear();

        List<String> placeholders = currentStory.getPlaceholders();
        inputPanel.setLayout(new BorderLayout(10,10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JLabel title = new JLabel("Fill in the words!", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 24));
        inputPanel.add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(placeholders.size(),2,5,5));
        for(String placeholder : placeholders){
        JLabel label = new JLabel(placeholder.substring(0,1).toUpperCase() + placeholder.substring(1) + ":");
        label.setFont(new Font("SansSerif", Font.BOLD, 14));
        JTextField textField  = new JTextField();
        textField.setFont(new Font("SansSerif", Font.BOLD, 14));

        formPanel.add(label);
        formPanel.add(textField);
        inputFields.add(textField);
        }
        JScrollPane scrollPane = new JScrollPane(formPanel);
        inputPanel.add(scrollPane, BorderLayout.CENTER);

        JButton generateButton = new JButton("Generate Story");
        generateButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        generateButton.addActionListener(e -> generateStory());
        inputPanel.add(generateButton, BorderLayout.SOUTH);

        cardLayout.show(mainPanel, "input");
        inputPanel.revalidate();
        inputPanel.repaint();
    }
    private void generateStory(){
        List<String> userWords = new ArrayList<>();
        for(JTextField field : inputFields){
            if(field.getText().trim().isEmpty()){
             JOptionPane.showMessageDialog(this, "Please fill in all the empty spaces!", "Missing Words", JOptionPane.ERROR_MESSAGE);
             return;
            }
            userWords.add(field.getText().trim());
        }
        String fullStory = currentStory.generateFullStory(userWords);
        storyTitleLabel.setText(currentStory.getTitle());
        storyContentLabel.setText(fullStory);

        cardLayout.show(mainPanel, "story");
    }
}
