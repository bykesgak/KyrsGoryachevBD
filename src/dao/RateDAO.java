package dao;

import model.LessonType;
import model.Rate;
import model.Subject;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RateDAO {

    private final Connection connection =
            DatabaseConnection.getInstance().getConnection();

    public void addRate(Rate rate) throws SQLException {

        String sql =
                "INSERT INTO rates(subject_id, lesson_type_id, hour_cost) VALUES(?,?,?)";

        PreparedStatement ps = connection.prepareStatement(sql);

        ps.setInt(1, rate.getSubject().getSubjectId());
        ps.setInt(2, rate.getLessonType().getLessonTypeId());
        ps.setDouble(3, rate.getHourCost());

        ps.executeUpdate();
    }

    public List<Rate> getAllRates() throws SQLException {

        List<Rate> rates = new ArrayList<>();

        String sql = """
                SELECT r.*,
                       s.name AS subject_name,
                       lt.name AS lesson_type_name
                FROM rates r
                JOIN subjects s
                    ON r.subject_id=s.subject_id
                JOIN lesson_types lt
                    ON r.lesson_type_id=lt.lesson_type_id
                """;

        Statement st = connection.createStatement();

        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {

            Subject subject = new Subject(
                    rs.getInt("subject_id"),
                    rs.getString("subject_name")
            );

            LessonType lessonType = new LessonType(
                    rs.getInt("lesson_type_id"),
                    rs.getString("lesson_type_name")
            );

            Rate rate = new Rate(
                    rs.getInt("rate_id"),
                    subject,
                    lessonType,
                    rs.getDouble("hour_cost")
            );

            rates.add(rate);
        }

        return rates;
    }

    public void updateRate(Rate rate) throws SQLException {

        String sql =
                "UPDATE rates SET subject_id=?, lesson_type_id=?, hour_cost=? WHERE rate_id=?";

        PreparedStatement ps = connection.prepareStatement(sql);

        ps.setInt(1, rate.getSubject().getSubjectId());
        ps.setInt(2, rate.getLessonType().getLessonTypeId());
        ps.setDouble(3, rate.getHourCost());
        ps.setInt(4, rate.getRateId());

        ps.executeUpdate();
    }

    public void deleteRate(int id) throws SQLException {

        PreparedStatement ps =
                connection.prepareStatement(
                        "DELETE FROM rates WHERE rate_id=?"
                );

        ps.setInt(1, id);

        ps.executeUpdate();
    }

}
