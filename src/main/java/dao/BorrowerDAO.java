package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Borrower;

public class BorrowerDAO {

    public List<Borrower> getAllBorrowers() {

        List<Borrower> borrowers = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM borrowers";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Borrower b = new Borrower();
                b.setId(rs.getInt("id"));
                b.setFullName(rs.getString("full_name"));
                b.setEmail(rs.getString("email"));
                b.setPhoneNumber(rs.getString("phone_number"));
                borrowers.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return borrowers;
    }

    public void addBorrower(String fullName, String email, String phoneNumber) {

        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO borrowers (full_name, email, phone_number, created_at, updated_at) VALUES (?, ?, ?, NOW(), NOW())";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, fullName);
            ps.setString(2, email);
            ps.setString(3, phoneNumber);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
