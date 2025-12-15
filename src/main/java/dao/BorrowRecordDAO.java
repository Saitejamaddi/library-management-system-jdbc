package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BorrowRecordDAO {

	public void borrowBook(int borrowerId, int bookId) {

		try {
			Connection con = DBConnection.getConnection();
			String sql = "INSERT INTO borrow_records (borrower_id, book_id, status, created_at, updated_at) VALUES (?, ?, 'BORROWED', NOW(), NOW())";
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, borrowerId);
			ps.setInt(2, bookId);

			ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void returnBook(int recordId) {

		try {
			Connection con = DBConnection.getConnection();
			String sql = "UPDATE borrow_records SET status = 'RETURNED', updated_at = NOW() WHERE id = ?";
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, recordId);
			ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public ResultSet getAllBorrowRecords() {

		try {
			Connection con = DBConnection.getConnection();
			String sql = "SELECT br.id, br.status, b.full_name AS borrower, bk.isbn AS book "
					+ "FROM borrow_records br " + "JOIN borrowers b ON br.borrower_id = b.id "
					+ "JOIN books bk ON br.book_id = bk.id";
			PreparedStatement ps = con.prepareStatement(sql);
			return ps.executeQuery();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	public ResultSet getBorrowHistoryByBorrower(int borrowerId) {

		try {
			Connection con = DBConnection.getConnection();
			String sql = "SELECT br.id, bk.isbn, br.status, br.created_at, br.updated_at " + "FROM borrow_records br "
					+ "JOIN books bk ON br.book_id = bk.id " + "WHERE br.borrower_id = ? "
					+ "ORDER BY br.created_at DESC";

			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, borrowerId);

			return ps.executeQuery();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	public boolean isBookAlreadyBorrowed(int bookId) {

		try {
			Connection con = DBConnection.getConnection();
			String sql = "SELECT COUNT(*) FROM borrow_records WHERE book_id = ? AND status = 'BORROWED'";
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, bookId);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				return rs.getInt(1) > 0;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

}
