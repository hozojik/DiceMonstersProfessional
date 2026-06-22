package dao;

import java.sql.Connection;

import util.DBManagerSSS;

public class TestDAO {

	public boolean testConnection() {

		try {
			Connection conn = DBManagerSSS.getConnection();

			System.out.println("DB接続成功");

			conn.close();

			return true;

		} catch (Exception e) {

			e.printStackTrace();

			System.out.println(e.getMessage());

			return false;
		}
	}
}