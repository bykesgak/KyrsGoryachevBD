package dao;

import model.LessonType;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LessonTypeDAO {

    private final Connection connection =
            DatabaseConnection.getInstance().getConnection();

    public void addLessonType(LessonType lessonType)
            throws SQLException {

        String sql =
                "INSERT INTO lesson_types(name) VALUES(?)";

        PreparedStatement ps =
                connection.prepareStatement(sql);

        ps.setString(1, lessonType.getName());

        ps.executeUpdate();

    }

    public List<LessonType> getAllLessonTypes()
            throws SQLException {

        List<LessonType> lessonTypes =
                new ArrayList<>();

        Statement st =
                connection.createStatement();

        ResultSet rs =
                st.executeQuery(
                        "SELECT * FROM lesson_types"
                );

        while (rs.next()) {

            lessonTypes.add(

                    new LessonType(

                            rs.getInt("lesson_type_id"),

                            rs.getString("name")

                    )

            );

        }

        return lessonTypes;

    }

    public LessonType getById(int id)
            throws SQLException {

        PreparedStatement ps =
                connection.prepareStatement(
                        "SELECT * FROM lesson_types WHERE lesson_type_id=?"
                );

        ps.setInt(1, id);

        ResultSet rs =
                ps.executeQuery();

        if (rs.next()) {

            return new LessonType(

                    rs.getInt("lesson_type_id"),

                    rs.getString("name")

            );

        }

        return null;

    }

    public void updateLessonType(LessonType lessonType)
            throws SQLException {

        PreparedStatement ps =
                connection.prepareStatement(
                        "UPDATE lesson_types SET name=? WHERE lesson_type_id=?"
                );

        ps.setString(1, lessonType.getName());

        ps.setInt(2, lessonType.getLessonTypeId());

        ps.executeUpdate();

    }

    public void deleteLessonType(int id)
            throws SQLException {

        PreparedStatement ps =
                connection.prepareStatement(
                        "DELETE FROM lesson_types WHERE lesson_type_id=?"
                );

        ps.setInt(1, id);

        ps.executeUpdate();

    }

}