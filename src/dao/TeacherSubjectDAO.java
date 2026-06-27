package dao;

import model.Subject;
import model.Teacher;
import model.TeacherSubject;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TeacherSubjectDAO {

    private final Connection connection =
            DatabaseConnection.getInstance().getConnection();

    public void addTeacherSubject(TeacherSubject teacherSubject)
            throws SQLException {

        String sql =
                "INSERT INTO teacher_subjects(teacher_id, subject_id) VALUES(?,?)";

        PreparedStatement ps =
                connection.prepareStatement(sql);

        ps.setInt(
                1,
                teacherSubject.getTeacher().getTeacherId()
        );

        ps.setInt(
                2,
                teacherSubject.getSubject().getSubjectId()
        );

        ps.executeUpdate();

    }

    public List<TeacherSubject> getAll()
            throws SQLException {

        List<TeacherSubject> list =
                new ArrayList<>();

        String sql = """
                SELECT ts.*,
                       t.last_name,
                       t.first_name,
                       t.middle_name,
                       t.phone,
                       t.experience,
                       s.name AS subject_name
                FROM teacher_subjects ts
                JOIN teachers t
                    ON ts.teacher_id=t.teacher_id
                JOIN subjects s
                    ON ts.subject_id=s.subject_id
                """;

        Statement st =
                connection.createStatement();

        ResultSet rs =
                st.executeQuery(sql);

        while (rs.next()) {

            Teacher teacher =
                    new Teacher(

                            rs.getInt("teacher_id"),

                            rs.getString("last_name"),

                            rs.getString("first_name"),

                            rs.getString("middle_name"),

                            rs.getString("phone"),

                            rs.getInt("experience")

                    );

            Subject subject =
                    new Subject(

                            rs.getInt("subject_id"),

                            rs.getString("subject_name")

                    );

            list.add(

                    new TeacherSubject(

                            teacher,

                            subject

                    )

            );

        }

        return list;

    }

    public void delete(int teacherId, int subjectId)
            throws SQLException {

        String sql =
                "DELETE FROM teacher_subjects WHERE teacher_id=? AND subject_id=?";

        PreparedStatement ps =
                connection.prepareStatement(sql);

        ps.setInt(1, teacherId);

        ps.setInt(2, subjectId);

        ps.executeUpdate();

    }

}