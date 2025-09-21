package personalnotejframe;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Jeffrey
 */
public class User {
    public String username;
    public String password;
    public Integer credentialID;
    
    public User(String newUsername, String newPassword) {
        this.username = newUsername;
        this.password = newPassword;
    }
    
    public User(Integer newCredentialID, String newUsername, String newPassword) {
        this.username = newUsername;
        this.password = newPassword;
        this.credentialID = newCredentialID;
    }
    
    public boolean search() {
        boolean result = false;
        String url = "jdbc:mysql://localhost:3306/mypersonalapp";
        String dbusername = "root";
        String dbpassword = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection connection = DriverManager.getConnection(url, dbusername, dbpassword);
            
            Statement statement = connection.createStatement();
            
            String sql = "SELECT * FROM credential WHERE Username=\"" + this.username + "\" AND Password=\"" + this.password + "\";";
            
            ResultSet resultSet = statement.executeQuery(sql);
            
            if (resultSet.next()) {
                this.credentialID = resultSet.getInt(1);
            } else {
                return false;
            }
            
            connection.close();
            result = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }
    
    public void create() {
        String url = "jdbc:mysql://localhost:3306/mypersonalapp";
        String dbusername = "root";
        String dbpassword = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection connection = DriverManager.getConnection(url, dbusername, dbpassword);
            
            Statement statement = connection.createStatement();
            
            String sql = "INSERT INTO credential (Username, Password) VALUES (?, ?)";
            
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            
            preparedStatement.setString(1, this.username);
            preparedStatement.setString(2, this.password);
            preparedStatement.execute();
            
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        search();
    }
}
