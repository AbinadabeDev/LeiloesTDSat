import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conectaDAO {
    public Connection connectDB() throws SQLException {
        String url = System.getenv().getOrDefault("LEILOES_DB_URL", "jdbc:mysql://localhost:3306/uc11");
        String usuario = System.getenv().getOrDefault("LEILOES_DB_USER", "root");
        String senha = System.getenv().getOrDefault("LEILOES_DB_PASSWORD", "");
        return DriverManager.getConnection(url, usuario, senha);
    }
}
