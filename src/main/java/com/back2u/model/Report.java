//This class represents a lost/found report submitted by a user.
package com.back2u.model;

public class Report 
{
    //private--> bcuz we have to encapsulate
    private int reportId;
    private String title;
    private String description;
    private String location;
    private String date;
    private String type;

    //to access/update--> use public getters and setters
    //reportId
    public void setReportId(int newReportId)
    {
        reportId=newReportId;
    }

    public int getReportId()
    {
        return reportId;
    }

    //title
    public void setTitle(String newTitle)
    {
        title=newTitle;
    }

    public String getTitle()
    {
        return title;
    }

    //description
    public void setDescription(String newDescription)
    {
        description=newDescription;
    }

    public String getDescription()
    {
        return description;
    }

    //location
    public void setLocation(String newLocation)
    {
        location=newLocation;
    }

    public String getLocation()
    {
        return location;
    }

    //date
    public void setDate(String newDate)
    {
        date=newDate;
    }

    public String getDate()
    {
        return date;
    }

    //type
    public void setType(String newType)
    {
        type=newType;
    }

    public String getType()
    {
        return type;
    }

    //why constructor and setter both?
    //- Report submit hui → constructor se initial details set at time of object creation.
    //- User ne report ka location correct kiya → setLocation() se update.
    
    public Report(int reportId, String title, String description, String location, String date, String type)
    {
        //- this.reportId → current object's instance variable.
        //- reportId → constructor ka parameter.
        this.reportId = reportId;
        this.title = title;
        this.description = description;
        this.location = location;
        this.date = date;
        this.type = type;
    }

// public String toString() is a predefined method of Java's Object class.

// By default, it returns a String containing the class name and hexadecimal hashcode representation of the object.
// Example: com.back2u.model.Report@5acf9800

// When we print an object using System.out.println(object),
// Java automatically calls that object's toString() method. [Class name + @ + object's hexadecimal hash code representation.](note: this is returned value...return type String hai dono alag baat hoti h)

// We override toString() to display the object's attributes in a readable format instead of the default representation.

// Return type remains String because we are overriding the original method.
// Return type and returned value are two different things:
// - Return type: String
// - Default returned value: Class name + @ + hexadecimal hashcode.
// - Overridden returned value: Customised object details.

public String toString()
{
    return "Report ID: " + reportId + "\n" + "Title: " + title + "\n" + "Description: " + description + "\n" + "Location: " + location + "\n" + "Date: " + date + "\n" + "Type: " + type + "\n";
}

}
