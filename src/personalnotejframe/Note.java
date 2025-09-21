/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personalnotejframe;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

/**
 *
 * @author Jeffrey
 */
public class Note extends File{
    public Note(String newTitle, String newSubtitle, String newDescription) {  // hanya ketika create data aja
        super(newTitle, newSubtitle, newDescription);
    }
    
    public Note(Integer newNoteID, String newTitle, String newSubtitle, String newDescription) {
        super(newNoteID, newTitle, newSubtitle, newDescription);
    }
    
    public void createNote(Integer Credential_ID) {
        // write to database
        String url = "jdbc:mysql://localhost:3306/mypersonalapp";
        String dbusername = "root";
        String dbpassword = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection connection = DriverManager.getConnection(url, dbusername, dbpassword);
            
            String sql = "INSERT INTO note (Credential_ID, Title, Subtitle, Description) VALUES (?, ?, ?, ?)";
            
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            
            preparedStatement.setInt(1, Credential_ID);
            preparedStatement.setString(2, this.title);
            preparedStatement.setString(3, this.subtitle);
            preparedStatement.setString(4, this.description);
            preparedStatement.execute();
            
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void deleteNote(Integer Credential_ID) {
        String url = "jdbc:mysql://localhost:3306/mypersonalapp";
        String dbusername = "root";
        String dbpassword = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection connection = DriverManager.getConnection(url, dbusername, dbpassword);
            
            Statement statement = connection.createStatement();
            
            String sql = "DELETE FROM note WHERE Credential_ID=" + Credential_ID + " AND Note_ID=" + this.fileID;
            
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.execute();
            
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void updateNote(Integer Credential_ID) {
        String url = "jdbc:mysql://localhost:3306/mypersonalapp";
        String dbusername = "root";
        String dbpassword = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection connection = DriverManager.getConnection(url, dbusername, dbpassword);
            
            // update data
            String sql = "UPDATE note SET Title=\"" + this.title + "\", Subtitle=\"" + this.subtitle + "\", Description=\"" + this.description + "\" WHERE Note_ID=" + this.fileID;
            
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.execute();
            
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
