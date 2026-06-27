package dao;

import model.Specialty;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SpecialtyDAO {

    private final Connection connection =
            DatabaseConnection.getInstance().getConnection();

    public void addSpecialty(Specialty specialty) throws SQLException {

        PreparedStatement ps = connection.prepareStatement(
                "INSERT INTO specialties(name) VALUES(?)");

        ps.setString(1, specialty.getName());

        ps.executeUpdate();

    }

    public List<Specialty> getAllSpecialties() throws SQLException {

        List<Specialty> list = new ArrayList<>();

        Statement st = connection.createStatement();

        ResultSet rs =
                st.executeQuery("SELECT * FROM specialties");

        while (rs.next()) {

            list.add(

                    new Specialty(

                            rs.getInt("specialty_id"),
                            rs.getString("name")

                    )

            );

        }

        return list;
    }

    public void updateSpecialty(Specialty specialty)
            throws SQLException {

        PreparedStatement ps =
                connection.prepareStatement(
                        "UPDATE specialties SET name=? WHERE specialty_id=?"
                );

        ps.setString(1, specialty.getName());

        ps.setInt(2, specialty.getSpecialtyId());

        ps.executeUpdate();

    }

    public void deleteSpecialty(int id)
            throws SQLException {

        PreparedStatement ps =
                connection.prepareStatement(
                        "DELETE FROM specialties WHERE specialty_id=?"
                );

        ps.setInt(1, id);

        ps.executeUpdate();

    }

}