package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Author;
import model.Book;

public class AuthorBookDAO {

	public void assignAuthorToBook(int authorId, int bookId) {

		try {
			Connection con = DBConnection.getConnection();
			String sql = "INSERT INTO author_book (author_id, book_id, created_at, updated_at) VALUES (?, ?, NOW(), NOW())";
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, authorId);
			ps.setInt(2, bookId);

			ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void deleteMappingsByAuthorId(int authorId) {

		try {
			Connection con = DBConnection.getConnection();
			String sql = "DELETE FROM author_book WHERE author_id = ?";
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, authorId);
			ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public List<Book> getBooksByAuthor(int authorId) {

		List<Book> books = new ArrayList<>();

		try {
			Connection con = DBConnection.getConnection();
			String sql = "SELECT b.id, b.isbn, b.publication_year, b.genre " + "FROM books b "
					+ "JOIN author_book ab ON b.id = ab.book_id " + "WHERE ab.author_id = ?";

			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, authorId);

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

	public List<Author> getAuthorsByBook(int bookId) {

		List<Author> authors = new ArrayList<>();

		try {
			Connection con = DBConnection.getConnection();
			String sql = "SELECT a.id, a.full_name, a.country, a.date_of_birth " + "FROM authors a "
					+ "JOIN author_book ab ON a.id = ab.author_id " + "WHERE ab.book_id = ?";

			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, bookId);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Author author = new Author();
				author.setId(rs.getInt("id"));
				author.setFullName(rs.getString("full_name"));
				author.setCountry(rs.getString("country"));
				author.setDateOfBirth(rs.getString("date_of_birth"));
				authors.add(author);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return authors;
	}

}
