
package in.kce.hospital.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import in.kce.hospital.model.User;
import in.kce.hospital.util.DBUtil;

public class UserDAO {

    // Register new user
    public boolean register(User user) {

        String sql = "INSERT INTO hospital_users (username, password) VALUES (?, ?)";

        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            return result > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Login user
    public boolean login(String username, String password) {

        String sql = "SELECT * FROM hospital_users WHERE username = ? AND password = ?";

        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            boolean status = rs.next();

            rs.close();
            ps.close();
            con.close();

            return status;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get all registered users
    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        String sql = "SELECT username, password FROM hospital_users";

        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                User user = new User();

                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));

                users.add(user);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return users;
    }
}
