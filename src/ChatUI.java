import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class ChatUI {
    private JTextArea messageArea;
    private JTextField inputField;
    private Consumer<String> sendCallback;
    private JFrame frame;

    public ChatUI() {
    }

    public ChatUI(Consumer<String> callback) {
        this.sendCallback = callback;
        // Create UI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            createUI();
        });
    }

    private void createUI() {
        frame = new JFrame("Chat Application");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 600);
        frame.setLocationRelativeTo(null);

        // Main panel - dark background
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(30, 30, 30));

        // Message area panel
        JPanel messagePanel = new JPanel();
        messagePanel.setLayout(new BorderLayout());
        messagePanel.setBackground(new Color(30, 30, 30));
        messagePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        messageArea = new JTextArea();
        messageArea.setEditable(false);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageArea.setFont(new Font("Courier New", Font.PLAIN, 18));
        messageArea.setBackground(new Color(45, 45, 45));
        messageArea.setForeground(new Color(255, 255, 255));
        messageArea.setCaretColor(new Color(255, 255, 255));
        messageArea.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JScrollPane scrollPane = new JScrollPane(messageArea);
        scrollPane.setBackground(new Color(45, 45, 45));
        scrollPane.getViewport().setBackground(new Color(45, 45, 45));
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(85, 85, 85), 1));

        messagePanel.add(scrollPane, BorderLayout.CENTER);

        // Input panel
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BorderLayout(10, 0));
        inputPanel.setBackground(new Color(30, 30, 30));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 18));
        inputField.setBackground(new Color(61, 61, 61));
        inputField.setForeground(new Color(255, 255, 255));
        inputField.setCaretColor(new Color(255, 255, 255));
        inputField.setBorder(BorderFactory.createLineBorder(new Color(85, 85, 85), 1));

        JButton sendButton = new JButton("Send");
        sendButton.setFont(new Font("Arial", Font.PLAIN, 18));
        sendButton.setBackground(new Color(13, 71, 161));
        sendButton.setForeground(new Color(255, 255, 255));
        sendButton.setFocusPainted(false);
        sendButton.setBorder(BorderFactory.createLineBorder(new Color(13, 71, 161), 1));
        sendButton.setPreferredSize(new Dimension(80, 40));
        sendButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        sendButton.addActionListener(e -> sendMessage());
        inputField.addActionListener(e -> sendMessage());

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        mainPanel.add(messagePanel, BorderLayout.CENTER);
        mainPanel.add(inputPanel, BorderLayout.SOUTH);

        frame.setContentPane(mainPanel);
        frame.setVisible(true);
        inputField.requestFocus();
    }

    private void sendMessage() {
        String message = inputField.getText().trim();

        if (!message.isEmpty()) {
            if (sendCallback != null) {
                try {
                    sendCallback.accept(message);
                } catch (Exception e) {
                    System.out.println("Send failed: " + e.getMessage());
                }
            }
            inputField.setText("");
            inputField.requestFocus();
        }
    }

    public void displayMessage(String message) {
        SwingUtilities.invokeLater(() -> {
            if (messageArea != null) {
                messageArea.append(message + "\n");
                messageArea.setCaretPosition(messageArea.getDocument().getLength());
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ChatUI();
        });
    }
}