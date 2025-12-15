package Library.dao;

import Library.db.DBConnection;
import Library.model.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MemberDAO {

    public void addMember(Member member) {

        String sql = "INSERT INTO members (member_id, name, phone, issued_book_id) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, member.getMemberId());
            ps.setString(2, member.getName());
            ps.setString(3, member.getPh_no());
            ps.setObject(4, null);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Member getMemberById(int memberId) {

        String sql = "SELECT * FROM members WHERE member_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, memberId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Member member = new Member(
                        rs.getInt("member_id"),
                        rs.getString("name"),
                        rs.getString("phone")
                );

                // 🔥 IMPORTANT
                Integer issuedBookId = (Integer) rs.getObject("issued_book_id");
                member.setIssuedBookId(issuedBookId);

                return member;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void updateIssuedBook(int memberId, Integer bookId) {

        String sql = "UPDATE members SET issued_book_id = ? WHERE member_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setObject(1, bookId);
            ps.setInt(2, memberId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
