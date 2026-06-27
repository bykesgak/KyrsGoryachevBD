package dao;

import model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    private final Connection connection =
            DatabaseConnection.getInstance().getConnection();

    public List<User> getAllUsers() throws SQLException {

        List<User> users = new ArrayList<>();

        Statement st = connection.createStatement();

        ResultSet rs = st.executeQuery(
                "SELECT * FROM users ORDER BY login");

        while (rs.next()) {

            users.add(new User(
                    rs.getInt("user_id"),
                    rs.getString("login"),
                    rs.getString("password_hash"),
                    rs.getString("role")
            ));
        }

        return users;
    }

    public boolean loginExists(String login, int excludeUserId)
            throws SQLException {

        String sql =
                "SELECT 1 FROM users WHERE BINARY login=? AND user_id<>?";

        PreparedStatement ps = connection.prepareStatement(sql);

        ps.setString(1, login);
        ps.setInt(2, excludeUserId);

        return ps.executeQuery().next();
    }

    public void register(User user) throws SQLException {

        String sql =
                "INSERT INTO users(login,password_hash,role) VALUES(?,?,?)";

        PreparedStatement ps =
                connection.prepareStatement(sql);

        ps.setString(1, user.getLogin());
        ps.setString(2, user.getPasswordHash());
        ps.setString(3, user.getRole());

        ps.executeUpdate();
    }

    public User login(String login, String password)
            throws SQLException {

        String sql =
                "SELECT * FROM users WHERE BINARY login=? AND password_hash=?";

        PreparedStatement ps =
                connection.prepareStatement(sql);

        ps.setString(1, login);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            return new User(
                    rs.getInt("user_id"),
                    rs.getString("login"),
                    rs.getString("password_hash"),
                    rs.getString("role")
            );
        }

        return null;
    }

    public void update(User user) throws SQLException {

        String sql =
                "UPDATE users SET login=?, password_hash=?, role=? WHERE user_id=?";

        PreparedStatement ps =
                connection.prepareStatement(sql);

        ps.setString(1, user.getLogin());
        ps.setString(2, user.getPasswordHash());
        ps.setString(3, user.getRole());
        ps.setInt(4, user.getUserId());

        ps.executeUpdate();
    }

    public void delete(int id) throws SQLException {

        PreparedStatement ps =
                connection.prepareStatement(
                        "DELETE FROM users WHERE user_id=?"
                );

        ps.setInt(1, id);

        ps.executeUpdate();
    }
}
