package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.example.config.Credintials;

public class UserDAO {
/* TODO 7: Define the database URL in a private static final String variable named ‘URL’. Intitialize it with the database url */
    private static final String URL = "jdbc:mysql://localhost:3306/clicknbuy";
    private static final String USERNAME = Credintials.UNAME;
    private static final String PASSWORD = Credintials.PWORD;
            /* TODO 8: Define the database username in a private static final String variable named ‘USERNAME’. Initialize it with the user name ‘root’ for database connection */
            /* TODO 9: Define the database password in a private static final String variable named ‘PASSWORD’. Initialize it with the password ‘password’ for database connection */
    public int addUser(User newUser) throws ClassNotFoundException, SQLException {

        Connection clickNBuyConnection = DatabaseUtility.getDbConnection(URL, USERNAME, PASSWORD);
        String insertQuery = "INSERT INTO clicknbuy.user (username, user_email, first_name, last_name, phone_number, reward_points) VALUES (?,?,?,?,?,?)";
        PreparedStatement insertPreparedStatement = clickNBuyConnection.prepareStatement(insertQuery);
        
        int insertIndex = 1;
        insertPreparedStatement.setString(insertIndex++, newUser.getUserName());
        insertPreparedStatement.setString(insertIndex++, newUser.getUserEmail());
        insertPreparedStatement.setString(insertIndex++, newUser.getFirstName());
        insertPreparedStatement.setString(insertIndex++, newUser.getLastName());
        insertPreparedStatement.setString(insertIndex++, newUser.getPhoneNumber());
        insertPreparedStatement.setInt(insertIndex++, newUser.getRewardPoints());
        
        
        int rowsUpdated = insertPreparedStatement.executeUpdate();
        return rowsUpdated;
    }
}
