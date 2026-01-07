package salesManager;

import java.util.ArrayList;

abstract class  product {
    //attribute
    protected String NameProduct;
    protected String IdProduct;
    protected int Price;
    protected  int Quantity;

    //method
    product(String NameProduct, String IdProduct, int Price, int  Quantity) {
        this.NameProduct = NameProduct;
        this.IdProduct = IdProduct;
        this.Price = Price;
        this.Quantity = Quantity;
    }

    product() {
        this.NameProduct = null;
        this.IdProduct = null;
        this.Price = 0;
        this.Quantity = 0;
    }

    public String getNameProduct() {
        return NameProduct;
    }

    public String getIdProduct() {
        return IdProduct;
    }

    public int getPrice() {
        return Price;
    }
    public int getQuantity(){
        return Quantity;
    }

    public void setNameProduct(String nameProduct) {
        NameProduct = nameProduct;
    }

    public void setIdProduct(String idProduct) {
        IdProduct = idProduct;
    }

    public void setPrice(int price) {
        Price = price;
    }
    public void setQuantity(int quantity) {
        Quantity = quantity;
    }

    public String InformationProduct() {
        return "Name: " + NameProduct + " , Price: " + Price +  " , Quantity: " + Quantity;
    }

    public static product CheckListByID(String ID, ArrayList<product> products){
        for(product i : products){
            if(i.getIdProduct().equals(ID)){
                return i;
            }

        }
        return null;
    }

}