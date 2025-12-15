package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Author;

public class AuthorDAO {

	public List<Author> getAllAuthors() {

		List<Author> authors = new ArrayList<>();

		try {
			Connection con = DBConnection.getConnection();
			String sql = "SELECT * FROM authors";
			PreparedStatement ps = con.prepareStatement(sql);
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

	public void addAuthor(String fullName, String country, String dateOfBirth) {

		try {
			Connection con = DBConnection.getConnection();
			String sql = "INSERT INTO authors (full_name, country, date_of_birth, created_at, updated_at) VALUES (?, ?, ?, NOW(), NOW())";
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setString(1, fullName);
			ps.setString(2, country);
			ps.setString(3, dateOfBirth);

			ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public Author getAuthorById(int id) {

		Author author = null;

		try {
			Connection con = DBConnection.getConnection();
			String sql = "SELECT * FROM authors WHERE id = ?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				author = new Author();
				author.setId(rs.getInt("id"));
				author.setFullName(rs.getString("full_name"));
				author.setCountry(rs.getString("country"));
				author.setDateOfBirth(rs.getString("date_of_birth"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return author;
	}

	public void deleteAuthor(int id) {

		try {
			Connection con = DBConnection.getConnection();
			String sql = "DELETE FROM authors WHERE id = ?";
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, id);
			ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void updateAuthor(int id, String fullName, String country, String dateOfBirth) {

	    try {
	        Connection con = DBConnection.getConnection();
	        String sql = "UPDATE authors SET full_name = ?, country = ?, date_of_birth = ?, updated_at = NOW() WHERE id = ?";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, fullName);
	        ps.setString(2, country);
	        ps.setString(3, dateOfBirth);
	        ps.setInt(4, id);

	        ps.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}


}
