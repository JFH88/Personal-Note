/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personalnotejframe;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author Jeffrey
 */
public class Plan extends Note{
    public String planDate;
    
    public Plan(String newTitle, String newSubtitle, String newDescription, String newPlanDate) {
        super(newTitle, newSubtitle, newDescription);
        this.planDate = newPlanDate;
    }
    
    public Plan(Integer newPlanID, String newTitle, String newSubtitle, String newDescription, String newPlanDate) {
        super(newPlanID, newTitle, newSubtitle, newDescription);
        this.planDate = newPlanDate;
    }
    
    public void setPlanDateToString(Date newPlanDate) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String planDate = sdf.format(newPlanDate);
        
        this.planDate = planDate;
    }
    
    public void createPlan(Integer Credential_ID) {
        // write to database
        String url = "jdbc:mysql://localhost:3306/mypersonalapp";
        String dbusername = "root";
        String dbpassword = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection connection = DriverManager.getConnection(url, dbusername, dbpassword);
            
            String sql = "INSERT INTO plan (Credential_ID, Title, Subtitle, Description, Plan_Date) VALUES (?, ?, ?, ?, ?)";
            
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            
            preparedStatement.setInt(1, Credential_ID);
            preparedStatement.setString(2, this.title);
            preparedStatement.setString(3, this.subtitle);
            preparedStatement.setString(4, this.description);
            preparedStatement.setString(5, this.planDate);
            preparedStatement.execute();
            
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void deletePlan(Integer Credential_ID) {
        String url = "jdbc:mysql://localhost:3306/mypersonalapp";
        String dbusername = "root";
        String dbpassword = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection connection = DriverManager.getConnection(url, dbusername, dbpassword);
            
            Statement statement = connection.createStatement();
            
            String sql = "DELETE FROM plan WHERE Credential_ID=" + Credential_ID + " AND Plan_ID=" + this.fileID;
            
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.execute();
            
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void updatePlanner(Integer Credential_ID) {
        String url = "jdbc:mysql://localhost:3306/mypersonalapp";
        String dbusername = "root";
        String dbpassword = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection connection = DriverManager.getConnection(url, dbusername, dbpassword);
            
            String sql = "UPDATE plan SET Title=\"" + this.title + "\", Subtitle=\"" + this.subtitle + "\", Description=\"" + this.description + "\", Plan_Date=DATE(\"" + this.planDate + "\") WHERE Plan_ID=" + this.fileID;
            
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            
            preparedStatement.execute();
            
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
