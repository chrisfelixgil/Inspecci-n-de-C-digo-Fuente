import screensframework.DBConnect.DBConnection;

public class DbQuickTest {
    public static void main(String[] args) {
        try {
            DBConnection.connect();
            System.out.println("OK: conexion a localhost:5432/ventas establecida.");
        } catch (Exception e) {
            System.out.println("FALLO: " + e.getMessage());
        }
    }
}
