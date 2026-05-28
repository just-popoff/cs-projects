public class Textbook
{
    private int studentID;
    private String name;
    private String subject;
    
    public Textbook(int studentID, String name, String subject)
    {
        this.name = name;
        this.subject = subject;
        this.studentID = studentID;
    }
    public int getStudentID()
    {
        return studentID;
    }
    public String getName()
    {
        return name;
    }   
    public String getSubject()
    {
        return subject;
    }
    public String toString()
    {
        return name + " for " + subject + " is checked out to student " + studentID + ".";
    }
}