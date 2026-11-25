package Collection;

public class Product {

    private int id;
    private String name;
    private double price;
    private String category;


    public Product(int id,String name,double price,String category){
        super();
        this.id=id;
        this.name=name;
        this.price=price;
        this.category=category;


    }

    public int getPid(){
        return id;
    }
    public void setPid(int id){
        this.id=id;
    }

    public String getPname(){
        return name;
    }
    public void setPname(String name){
        this.name=name;

    }

    public double getPprice(){
        return price;

    }

    public void setPprice(double price){
        this.price = price;
    }

    public String getPcategory(){
        return category;
    }
    public void setPcategory(String category){
        this.category= category;
    }


    void display()
    {
        System.out.println("Id       :"+id);
        System.out.println("Name     :"+name);
        System.out.println("Price    :"+price);
        System.out.println("Category :"+category);
    }
     
    public String toString(){
        return "Product[Id:"+id+",Name:"+name+",price:"+price+",category:"+category+"] ";
    }
}
