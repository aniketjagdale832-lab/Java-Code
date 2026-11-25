package Collection;

import java.util.Arrays;
import java.util.List;

public class ProductList {
    public static void main(String[] args) {
        

        List<Product>  products = Arrays.asList(
            new Product(1,"Laptop",50000,"Electric"),
            new Product(2,"Mobile",20000,"Electric"),
            new Product(3,"Charger",2000,"Electric"),
            new Product(4,"Freeze",40000,"Electric"));
       
         for(int i=0;i<products.size();i++){
            System.out.println(products.get(i));
            
            
            System.out.println("===========================");
         }
         
         
         
        // for (Product product:products){
        //     product.display();
        //     System.out.println("==========================");
        // }

        // for (Product product:products){
        //     if(product.getPPrice()>20000){
        //         product.display();
        //         System.out.println("====================");
        //     }
        // }

        // for(Product product:products){
        //     if(product.getPname().equals("Laptop")){
        //       double changeprice= product.getPprice();
        //       product.setPprice(changeprice+15000);
        //       product.display();


        //     }
        // }

        // for (Product product:products){
        //     if(product.getPname().startsWith("L")){
        //         double changPrice = product.getPprice();
        //         product.setPprice(changPrice+30000);
        //     }
        //     product.display();
        //     System.out.println("==============================");
        // }

   
    }

    
    
}
