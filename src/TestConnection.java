import dao.DatabaseConnection;

public class TestConnection {

    public static void main(String[] args) {

        DatabaseConnection db = DatabaseConnection.getInstance();

        if (db.getConnection() != null) {
            System.out.println("Соединение установлено!");
        } else {
            System.out.println("Ошибка подключения!");
        }

    }
}