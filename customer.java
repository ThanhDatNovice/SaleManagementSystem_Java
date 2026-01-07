package salesManager;


import java.util.ArrayList;
import java.util.Scanner;

import static salesManager.product.CheckListByID;

public class customer extends person {
    private cart mycart = new cart();

    customer(String id){
        super(id);
    }
    customer(String id, int membership){
        super(id, membership);
    }

    @Override
    void mainPage(store shop) {
        int loop = 1;
        do{
            System.out.println("\t\t\tMenu:");
            System.out.println("1/ xem danh sách toàn bộ sản phẩm tại cửa hàng");
            System.out.println("2/ thêm vào giỏ hàng");
            System.out.println("3/ Kiểm tra giỏ hàng");
            System.out.println("4/ Xóa sản phẩn phỏi giỏ hàng");
            System.out.println("5/ Xóa toàn bộ sản phâm trong giỏ hàng");
            System.out.println("6/ Thanh toán");
            System.out.println("0/ break out");
            System.out.println("_Choose: ");
            int choose = new Scanner(System.in).nextInt();

            //Cập nhật tất cả sản phẩm tại cửa hàng.
            ArrayList<product> ListProductsCopy = shop.getProducts();
            if(choose == 1){
                System.out.println("\tThere are products in the store:");
                for (product i : ListProductsCopy) {
                    System.out.println("Id: " + i.getIdProduct() + " - " + i.InformationProduct());
                }
            }else if(choose == 2){
                System.out.println("_Enter ID of the product:");
                String id = new Scanner(System.in).nextLine();


                product targetProduct = CheckListByID(id, ListProductsCopy);
                if(targetProduct != null){
                    product newProduct = new food(targetProduct.getNameProduct(), targetProduct.getIdProduct(),targetProduct.getPrice(), targetProduct.getQuantity());
                    mycart.AddProduct(newProduct);

                    System.out.println("_Enter Quantity for the products:");
                    int quantity = new Scanner(System.in).nextInt();
                    newProduct.setQuantity(quantity);
                }else {
                    System.out.println("don't find product or product is not exist.");
                }
            }else if(choose == 3){
                int size = mycart.checksize(mycart.getMyCart());
                if(size == 0){
                    System.out.println("There are no products in the store");
                }else{
                    ArrayList<product> ListCart = mycart.getMyCart();
                    for(product i : ListCart){
                        System.out.println("_ID: " + i.getIdProduct() + " - " + i.InformationProduct());
                    }
                }
            }else if(choose == 4){
                System.out.println("_Enter ID of the product:");
                String id = new Scanner(System.in).nextLine();

                ArrayList<product> copyMyCart = mycart.getMyCart();

                product targetProduct =  product.CheckListByID(id, copyMyCart);
                if(targetProduct != null){
                    System.out.println("_Enter Quantity you would like delte for the products: (" +targetProduct.InformationProduct() +")");
                    int  quanityDelete = new Scanner(System.in).nextInt();

                        //nếu só lượng không qua so luong trong gio hang thì tru ra. nguoi lai thi xóa khoi gio hang
                        if(targetProduct.getQuantity() > quanityDelete){
                            targetProduct.setQuantity(targetProduct.getQuantity() - quanityDelete);
                        }else {
                            mycart.RemoveProduct(targetProduct);
                        }
                }else {
                    System.out.println("don't find product or product is not exist.");
                }
            }else  if(choose == 5){
                mycart.RemoveAllProducts();
                System.out.println("Clear all products in store");
            }
            else if(choose == 6) {
                double discount = 1;
                if (membership == 1) {
                    discount = 0.7f;
                }
                System.out.println("the amount to be paid for the products : " + mycart.SumPriceOfCart()*discount);
                for (product i : mycart.getMyCart()) {
                    for(product j : ListProductsCopy){
                        if(i.getIdProduct().equals(j.getIdProduct())){
                            j.setQuantity(j.getQuantity()-i.getQuantity());
                        }
                    }
                }
                mycart.RemoveAllProducts();
            }else if(choose == 0){
                loop = 0;
            }
        }while(loop == 1);
    }

    customer(String name, String Id, int age, int membership) {
        super(name, Id, age, membership);
    }

    public void pay() {
        System.out.println("Money you can pay is : " + mycart.SumPriceOfCart());
        System.out.println("What do you want Payment method ?\n_Cash or pay online? :  ");
    }
    public void addToCart(product p) {
        mycart.AddProduct(p);
    }
    public void deleteFromCart(product p) {
        mycart.RemoveProduct(p);
    }
    public void deleteAllFromCart() {
        mycart.RemoveAllProducts();
    }
    public void showMyCart() {
        mycart.ShowCart();
    }
}
