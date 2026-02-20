import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        int choice = JOptionPane.showOptionDialog(
                null,
                "Выберите режим работы:",
                "Communication in Russia",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                new String[]{"Запустить сервер", "Подключиться как клиент"},
                "Запустить сервер"
        );

        if (choice == 0) {
            Server server = new Server();
            server.start(8080);
        } else if (choice == 1) {
            String host = JOptionPane.showInputDialog("Введите IP-адрес сервера:", "localhost");
            Client client = new Client();
            client.connect(host, 8080);
        }
    }
}
