package com.booking.database

import java.sql.Connection
import java.sql.DriverManager
import java.sql.ResultSet
import java.sql.Statement
import com.kms.katalon.core.annotation.Keyword

/**
 * Author : Mafasyafa Annisa Zukhruff
 * Description: Custom Keyword untuk koneksi dan eksekusi query ke Database.
 * Note: Database connection, table structure, dan environment database tidak disediakan pada studi kasus sehingga query dibuat berdasarkan asumsi struktur tabel yang diberikan.
 */
class DBHelper {

	private static Connection connection = null

	/**
	 * Membuka koneksi ke database menggunakan JDBC
	 */
	@Keyword
	static void connectDB() {
		if (connection == null || connection.isClosed()) {
			String dbUrl = 'jdbc:mysql://localhost:3306/venue_booking'
			String dbUser = 'root'
			String dbPassword = ''
			String dbDriver = 'com.mysql.cj.jdbc.Driver'
			
			Class.forName(dbDriver)
			connection = DriverManager.getConnection(dbUrl, dbUser, dbPassword)
		}
	}

	/**
	 * Menutup koneksi database
	 */
	@Keyword
	static void closeDB() {
		if (connection != null && !connection.isClosed()) {
			connection.close()
			connection = null
		}
	}

	/**
	 * Mengeksekusi query yang mengembalikan nilai count (integer)
	 * @param query Query SQL SELECT COUNT
	 * @return Hasil perhitungan (int)
	 */
	@Keyword
	static int executeCountQuery(String query) {
		connectDB()
		Statement stmt = connection.createStatement()
		ResultSet rs = stmt.executeQuery(query)
		int count = 0
		if (rs.next()) {
			count = rs.getInt(1)
		}
		rs.close()
		stmt.close()
		closeDB()
		return count
	}

	/**
	 * Mengeksekusi query yang mengembalikan single string value
	 * @param query Query SQL SELECT 
	 * @return Hasil dari kolom pertama (String)
	 */
	@Keyword
	static String executeStringQuery(String query) {
		connectDB()
		Statement stmt = connection.createStatement()
		ResultSet rs = stmt.executeQuery(query)
		String result = ""
		if (rs.next()) {
			result = rs.getString(1)
		}
		rs.close()
		stmt.close()
		closeDB()
		return result
	}

	/**
	 * Mengeksekusi query yang mengembalikan satu baris data dalam bentuk Map
	 * @param query Query SQL SELECT
	 * @return Map berisi nama kolom sebagai key dan nilainya sebagai value
	 */
	@Keyword
	static Map<String, String> executeMapQuery(String query) {
		connectDB()
		Statement stmt = connection.createStatement()
		ResultSet rs = stmt.executeQuery(query)
		Map<String, String> resultMap = [:]
		
		if (rs.next()) {
			def metaData = rs.getMetaData()
			int columnCount = metaData.getColumnCount()
			for (int i = 1; i <= columnCount; i++) {
				String colName = metaData.getColumnName(i)
				String colVal = rs.getString(i)
				resultMap.put(colName, colVal != null ? colVal : "")
			}
		}
		rs.close()
		stmt.close()
		closeDB()
		return resultMap
	}
}
