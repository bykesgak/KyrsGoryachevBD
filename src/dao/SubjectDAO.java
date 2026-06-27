package dao;

import model.Subject;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SubjectDAO {

    private final Connection connection =
            DatabaseConnection.getInstance().getConnection();

    public List<Subject> getAllSubjects() {

        List<Subject> subjects = new ArrayList<>();

        try {

            String sql = "SELECT * FROM subjects ORDER BY subject_id";

            PreparedStatement ps = connection.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Subject subject = new Subject();

                subject.setSubjectId(rs.getInt("subject_id"));
                subject.setName(rs.getString("name"));

                subjects.add(subject);

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return subjects;
    }

    public void addSubject(Subject subject) {

        try {

            String sql = "INSERT INTO subjects(name) VALUES(?)";

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, subject.getName());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void updateSubject(Subject subject) {

        try {

            String sql =
                    "UPDATE subjects SET name=? WHERE subject_id=?";

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, subject.getName());
            ps.setInt(2, subject.getSubjectId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }


    public void deleteSubject(int subjectId) {

        try {

            String sql =
                    "DELETE FROM subjects WHERE subject_id=?";

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setInt(1, subjectId);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

}