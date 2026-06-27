package dao;

import model.Direction;
import model.Group;
import model.Specialty;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GroupDAO {

    private final Connection connection =
            DatabaseConnection.getInstance().getConnection();

    public List<Group> getAllGroups() {

        List<Group> groups = new ArrayList<>();

        try {

            String sql = """
                    SELECT g.*,
                           s.name AS specialty_name,
                           d.name AS direction_name
                    FROM student_groups g
                    JOIN specialties s
                        ON g.specialty_id = s.specialty_id
                    JOIN directions d
                        ON g.direction_id = d.direction_id
                    ORDER BY g.group_id
                    """;

            PreparedStatement ps = connection.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Specialty specialty = new Specialty(
                        rs.getInt("specialty_id"),
                        rs.getString("specialty_name")
                );

                Direction direction = new Direction(
                        rs.getInt("direction_id"),
                        rs.getString("direction_name")
                );

                Group group = new Group(
                        rs.getInt("group_id"),
                        rs.getString("name"),
                        rs.getInt("students_count"),
                        direction,
                        specialty
                );

                groups.add(group);

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return groups;
    }


    public void addGroup(Group group) {

        try {

            String sql = """
                    INSERT INTO student_groups
                    (name, students_count, specialty_id, direction_id)
                    VALUES (?, ?, ?, ?)
                    """;

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, group.getName());
            ps.setInt(2, group.getStudentsCount());
            ps.setInt(3, group.getSpecialty().getSpecialtyId());
            ps.setInt(4, group.getDirection().getDirectionId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }


    public void updateGroup(Group group) {

        try {

            String sql = """
                    UPDATE student_groups
                    SET name=?,
                        students_count=?,
                        specialty_id=?,
                        direction_id=?
                    WHERE group_id=?
                    """;

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, group.getName());
            ps.setInt(2, group.getStudentsCount());
            ps.setInt(3, group.getSpecialty().getSpecialtyId());
            ps.setInt(4, group.getDirection().getDirectionId());
            ps.setInt(5, group.getGroupId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }


    public void deleteGroup(int id) {

        try {

            PreparedStatement ps = connection.prepareStatement(
                    "DELETE FROM student_groups WHERE group_id=?");

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

}