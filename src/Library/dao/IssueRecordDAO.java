package Library.dao;

import Library.db.DBConnection;
import Library.model.IssueRecord;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class IssueRecordDAO {

    public void addIssueRecord(IssueRecord record) {

        String sql = "INSERT INTO issue_records (record_id, book_id, member_id, issue_date, return_date) " +
                "VALUES (?, ?, ?, ?, NULL)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, record.getRecordId());
            ps.setInt(2, record.getBookId());
            ps.setInt(3, record.getMemberId());
            ps.setDate(4, java.sql.Date.valueOf(record.getIssueDate()));

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 🔥 FIXED: update by book_id
    public void markReturnedByBook(int bookId, LocalDate returnDate) {

        String sql = "UPDATE issue_records SET return_date = ? " +
                "WHERE book_id = ? AND return_date IS NULL";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, java.sql.Date.valueOf(returnDate));
            ps.setInt(2, bookId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<IssueRecord> getAllRecords() {

        List<IssueRecord> records = new ArrayList<>();
        String sql = "SELECT * FROM issue_records";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                IssueRecord record = new IssueRecord(
                        rs.getInt("record_id"),
                        rs.getInt("book_id"),
                        rs.getInt("member_id")
                );

                record.setIssueDate(rs.getDate("issue_date").toLocalDate());

                if (rs.getDate("return_date") != null) {
                    record.setReturnDate(rs.getDate("return_date").toLocalDate());
                }

                records.add(record);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return records;
    }
}
