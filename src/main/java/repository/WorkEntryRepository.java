package repository;

import config.DatabaseConfig;
import model.WorkEntry;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

public class WorkEntryRepository {
	public void save(WorkEntry entry) throws SQLException {
		String sql = """
				INSERT INTO work_entries (work_date, start_time, end_time, break_minutes, note)
				VALUES (?, ?, ?, ?, ?)
				""";

		try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setDate(1, Date.valueOf(entry.getWorkDate()));
			ps.setTime(2, Time.valueOf(entry.getStartTime()));
			ps.setTime(3, Time.valueOf(entry.getEndTime()));
			ps.setInt(4, entry.getBreakMinutes());
			ps.setString(5, entry.getNote());

			ps.executeUpdate();
		}
	}
	
	public boolean deleteById(long id) throws SQLException {
        String sql = "DELETE FROM work_entries WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;
        }
    }

	public List<WorkEntry> findAll() throws SQLException {
		String sql = """
				SELECT id, work_date, start_time, end_time, break_minutes, note
				FROM work_entries
				ORDER BY work_date DESC, id DESC
				""";

		List<WorkEntry> entries = new ArrayList<>();

		try (Connection conn = DatabaseConfig.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				long id = rs.getLong("id");
				Date sqlDate = rs.getDate("work_date");
				Time sqlStart = rs.getTime("start_time");
				Time sqlEnd = rs.getTime("end_time");
				int breakMinutes = rs.getInt("break_minutes");
				String note = rs.getString("note");

				WorkEntry entry = new WorkEntry(id, sqlDate != null ? sqlDate.toLocalDate() : null,
						sqlStart != null ? sqlStart.toLocalTime() : null, sqlEnd != null ? sqlEnd.toLocalTime() : null,
						breakMinutes, note);
				entries.add(entry);
			}
		}

		return entries;
	}
}
