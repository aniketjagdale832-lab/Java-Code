package Encapsulation;

public class Employee {

    private int eid;
    private String ename;
    private String eemail;
    private double esalary;

    // getter id
    public int getEid()
    {
        return eid;

    }
    // setter id
    public void setEid(int eid)
    {
        this.eid=eid;

    }

    // getter name
    public String getEname()
    {
        return ename;
    }
    // setter name
    public void setEname(String ename)
    {
        this.ename=ename;

    }
    // getter email
    public String getEemail()
    {
        return eemail;
    }
    // setter email
    public void setEemail(String eemail)
    {
        this.eemail=eemail;

    }

    // getter salary
    public double getEsalary()
    {
        return esalary;
    }
    // setter salary
    public void  setEsalary(double esalary)
    {
        this.esalary=esalary;

    }
}
