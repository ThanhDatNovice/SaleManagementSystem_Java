package salesManager;

import java.util.ArrayList;

public class cart {
    private ArrayList<product> products = new ArrayList<>();


    //method

    public int checksize(ArrayList<product> pdArr) {
        if (pdArr.size() == 0) {
            return 0;
        }
        return pdArr.size();
    }

    public   void AddProduct(product p){
        products.add(p);
    }
    public  void RemoveProduct(product p){
        if (checksize(products) == 0) {
            return;
        }
        products.remove(p);
    }
    public  void RemoveAllProducts(){
        products.clear();
    }
    public  void ShowCart(){
        if (checksize(products)==0){
            return;
        }
        for(product p : products){
            System.out.println(p.InformationProduct());
        }
    }
    public int SumPriceOfCart(){
        if(products.size() == 0){
            System.out.println(" your cart is empty");
            return 0;
        }
        int sum = 0;
        for(product p : products){
            sum += p.getPrice() * p.getQuantity();
        }
        return sum;
    }

    public ArrayList<product> getMyCart() {
        return products;
    }
}
