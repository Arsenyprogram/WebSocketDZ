package org.example;

import javax.swing.*;
import java.awt.*;

public class ClientGUI {

    private JFrame frame;
    private JTextArea chatArea;
    private JTextField messageField;
    private JButton sendButton;

    public ClientGUI(Client client) {
        frame = new JFrame("Chat");
        chatArea = new JTextArea();
        messageField = new JTextField();
        sendButton = new JButton("Send");

        chatArea.setEditable(false);

        frame.setLayout(new BorderLayout());
        frame.add(new JScrollPane(chatArea), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(messageField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        sendButton.addActionListener(e -> {
            client.sendMessageFromGUI(messageField.getText());
            messageField.setText("");
        });

        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // Получение сообщений от сервера
        client.setOnMessageReceived(chatArea::append);
    }
}
