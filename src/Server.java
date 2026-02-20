import java.io.*;
import java.net.*;
import java.util.*;
import javax.swing.*;
import java.awt.*;

public class Server {
    private ServerSocket serverSocket;
    private Socket clientSocket;
    private PrintWriter out;
    private BufferedReader in;
    private JTextArea chatArea;
    private JFrame frame;

    public Server() {
        frame = new JFrame("Communication in Russia — Сервер");
        chatArea = new JTextArea(20, 40);
        chatArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(chatArea);

        frame.add(scrollPane, BorderLayout.CENTER);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    public void start(int port) {
        try {
            serverSocket = new ServerSocket(port);
            chatArea.append("Сервер запущен на порту " + port + "\n");
            clientSocket = serverSocket.accept();
            chatArea.append("Клиент подключился!\n");

            out = new PrintWriter(clientSocket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                chatArea.append("Клиент: " + inputLine + "\n");
                if (inputLine.equalsIgnoreCase("exit")) {
                    break;
                }
            }

            stop();
        } catch (IOException e) {
            chatArea.append("Ошибка сервера: " + e.getMessage() + "\n");
        }
    }

    public void sendMessage(String message) {
        if (out != null) {
            out.println(message);
            chatArea.append("Вы: " + message + "\n");
        }
    }

    public void stop() {
        try {
            if (in != null) in.close();
            if (out != null) out.close();
            if (clientSocket != null) clientSocket.close();
            if (serverSocket != null) serverSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public JFrame getFrame() { return frame; }
    public JTextArea getChatArea() { return chatArea; }
}
