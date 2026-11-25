package Collection;

public class Employee {

    private int eid;
    private String ename;
    private String eaddress;
    private double esalary;
    private String egender;


    void display(){

        System.out.println("Id      :"+eid);
        System.out.println("Name    :"+ename);
        System.out.println("Address :"+eaddress);
        System.out.println("Salary  :"+esalary);
        System.out.println("Gender  :"+egender);

    }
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
    public String getEaddress()
    {
        return eaddress;
    }
    // setter email
    public void setEaddress(String eaddress)
    {
        this.eaddress=eaddress;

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

    public String getEgender()
    {
        return egender;
    }
    // setter email
    public void setEgender(String egender)
    {
        this.egender=egender;

    }
    public Employee(int eid,String ename,String eaddress,double esalary ,String egender){ 
        super();
        this.eid=eid;
        this.ename=ename;
        this.eaddress=eaddress;
        this.esalary=esalary;
        this.egender=egender;


    }
    
}
