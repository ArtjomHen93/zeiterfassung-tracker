package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {

	private static final String URL = "jdbc:mysql://localhost:3306/zeiterfassung_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Europe/Berlin";
	private static final String USER = "root";

	private DatabaseConfig() {
	}

	public static Connection getConnection() throws SQLException {
		String password = System.getenv("DB_PASSWORD");
		if (password == null) {
			password = "";
		}
		return DriverManager.getConnection(URL, USER, password);
	}
}