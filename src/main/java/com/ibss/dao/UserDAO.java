package com.ibss.dao;

import com.ibss.model.User;
import com.ibss.util.DBUtil;
import com.ibss.util.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public static User validate(String username, String password) {

        User user = null;

        String sql =
            "SELECT UserID, Username, Password, Role " +
            "FROM IBSS_Users WHERE Username = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String hashedPassword = rs.getString("Password");

                if (PasswordUtil.verifyPassword(password, hashedPassword)) {

                    user = new User();
                    user.setUserId(rs.getInt("UserID"));
                    user.setUsername(rs.getString("Username"));
                    user.setRole(rs.getString("Role"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }



    public static boolean insertUser(String username,
        String hashedPassword,
        String role) {

String sql =
"INSERT INTO IBSS_Users (Username, Password, Role) VALUES (?, ?, ?)";

try (Connection con = DBUtil.getConnection();
PreparedStatement ps = con.prepareStatement(sql)) {

ps.setString(1, username);
ps.setString(2, hashedPassword);
ps.setString(3, role);

ps.executeUpdate();
return true;

} catch (Exception e) {
return false;
}
}

}
