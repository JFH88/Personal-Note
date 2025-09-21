/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personalnotejframe;

/**
 *
 * @author Jeffrey
 */

abstract class File {
    public String title;
    public String subtitle;
    public String description;
    public Integer fileID;
    public String dateCreated;
    public String dateUpdated;
    
    public File(String newTitle, String newSubtitle, String newDescription) {
        this.title = newTitle;
        this.subtitle = newSubtitle;
        this.description = newDescription;
        this.fileID = -1;
        
        System.out.println("File added successfully");
    }
    
    public File(Integer newFileID, String newTitle, String newSubtitle, String newDescription) {
        this.title = newTitle;
        this.subtitle = newSubtitle;
        this.description = newDescription;
        this.fileID = newFileID;
        
        System.out.println("File added successfully");
    }
}

// https://stackoverflow.com/questions/2400955/how-to-store-java-date-to-mysql-datetime-with-jpa
// https://stackoverflow.com/questions/59147960/how-to-insert-into-mysql-database-with-java