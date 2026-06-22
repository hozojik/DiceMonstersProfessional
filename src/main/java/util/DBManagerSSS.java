package util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBManagerSSS {

	private static final String DRIVER_CLASS = "com.microsoft.sqlserver.jdbc.SQLServerDriver";

	public static Connection getConnection()
			throws SQLException, ClassNotFoundException {

		try {

			Properties prop = new Properties();

			InputStream is = DBManagerSSS.class
					.getClassLoader()
					.getResourceAsStream("db.properties");

			if (is == null) {
				throw new RuntimeException("db.properties が見つかりません");
			}

			prop.load(is);

			String jdbcUrl = prop.getProperty("db.url");

			Class.forName(DRIVER_CLASS);

			return DriverManager.getConnection(jdbcUrl);

		} catch (Exception e) {
			throw new SQLException("DB接続設定の読み込みに失敗しました", e);
		}
	}
}