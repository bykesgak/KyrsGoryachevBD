package dao;

import model.Direction;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DirectionDAO {

    private final Connection connection =
            DatabaseConnection.getInstance().getConnection();

    public void addDirection(Direction direction)
            throws SQLException {

        PreparedStatement ps =
                connection.prepareStatement(
                        "INSERT INTO directions(name) VALUES(?)"
                );

        ps.setString(1, direction.getName());

        ps.executeUpdate();

    }

    public List<Direction> getAllDirections()
            throws SQLException {

        List<Direction> directions =
                new ArrayList<>();

        Statement st =
                connection.createStatement();

        ResultSet rs =
                st.executeQuery(
                        "SELECT * FROM directions"
                );

        while (rs.next()) {

            directions.add(

                    new Direction(

                            rs.getInt("direction_id"),

                            rs.getString("name")

                    )

            );

        }

        return directions;

    }

    public void updateDirection(Direction direction)
            throws SQLException {

        PreparedStatement ps =
                connection.prepareStatement(
                        "UPDATE directions SET name=? WHERE direction_id=?"
                );

        ps.setString(
                1,
                direction.getName()
        );

        ps.setInt(
                2,
                direction.getDirectionId()
        );

        ps.executeUpdate();

    }

    public void deleteDirection(int id)
            throws SQLException {

        PreparedStatement ps =
                connection.prepareStatement(
                        "DELETE FROM directions WHERE direction_id=?"
                );

        ps.setInt(1, id);

        ps.executeUpdate();

    }

}
