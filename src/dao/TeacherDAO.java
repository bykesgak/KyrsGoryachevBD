package dao;

import model.Teacher;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TeacherDAO {

    private final Connection connection =
            DatabaseConnection.getInstance().getConnection();

    public List<Teacher> getAllTeachers() {

        List<Teacher> list = new ArrayList<>();

        String sql = "SELECT * FROM teachers ORDER BY last_name";

        try (PreparedStatement ps =
                     connection.prepareStatement(sql);

             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Teacher teacher = new Teacher();

                teacher.setTeacherId(rs.getInt("teacher_id"));
                teacher.setLastName(rs.getString("last_name"));
                teacher.setFirstName(rs.getString("first_name"));
                teacher.setMiddleName(rs.getString("middle_name"));
                teacher.setPhone(rs.getString("phone"));
                teacher.setExperience(rs.getInt("experience"));

                list.add(teacher);

            }

        }

        catch (SQLException e) {

            e.printStackTrace();

        }

        return list;

    }
    public boolean addTeacher(Teacher teacher) {

        String sql = """
            INSERT INTO teachers
            (last_name, first_name, middle_name, phone, experience)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, teacher.getLastName());
            ps.setString(2, teacher.getFirstName());
            ps.setString(3, teacher.getMiddleName());
            ps.setString(4, teacher.getPhone());
            ps.setInt(5, teacher.getExperience());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
    public boolean updateTeacher(Teacher teacher) {

        String sql = """
            UPDATE teachers
            SET last_name=?,
                first_name=?,
                middle_name=?,
                phone=?,
                experience=?
            WHERE teacher_id=?
            """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, teacher.getLastName());
            ps.setString(2, teacher.getFirstName());
            ps.setString(3, teacher.getMiddleName());
            ps.setString(4, teacher.getPhone());
            ps.setInt(5, teacher.getExperience());
            ps.setInt(6, teacher.getTeacherId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
    public boolean deleteTeacher(int id) {

        String sql =
                "DELETE FROM teachers WHERE teacher_id=?";

        try (PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        }

        catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }

}