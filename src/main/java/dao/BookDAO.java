package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Book;

public class BookDAO {

	public List<Book> getAllBooks() {
		List<Book> books = new ArrayList<>();

		try {
			Connection con = DBConnection.getConnection();
			String sql = "SELECT * FROM books";
			PreparedStatement ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Book book = new Book();
				book.setId(rs.getInt("id"));
				book.setIsbn(rs.getString("isbn"));
				book.setPublicationYear(rs.getString("publication_year"));
				book.setGenre(rs.getString("genre"));
				books.add(book);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return books;
	}

	public void addBook(String isbn, String publicationYear, String genre) {

		try {
			Connection con = DBConnection.getConnection();
			String sql = "INSERT INTO books (isbn, publication_year, genre, created_at, update_at) VALUES (?, ?, ?, NOW(), NOW())";
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setString(1, isbn);
			ps.setString(2, publicationYear);
			ps.setString(3, genre);

			ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void deleteBook(int id) {

		try {
			Connection con = DBConnection.getConnection();
			String sql = "DELETE FROM books WHERE id = ?";
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, id);
			ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public Book getBookById(int id) {

		Book book = null;

		try {
			Connection con = DBConnection.getConnection();
			String sql = "SELECT * FROM books WHERE id = ?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				book = new Book();
				book.setId(rs.getInt("id"));
				book.setIsbn(rs.getString("isbn"));
				book.setPublicationYear(rs.getString("publication_year"));
				book.setGenre(rs.getString("genre"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return book;
	}

	public void updateBook(int id, String isbn, String publicationYear, String genre) {

		try {
			Connection con = DBConnection.getConnection();
			String sql = "UPDATE books SET isbn = ?, publication_year = ?, genre = ?, update_at = NOW() WHERE id = ?";
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setString(1, isbn);
			ps.setString(2, publicationYear);
			ps.setString(3, genre);
			ps.setInt(4, id);

			ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
