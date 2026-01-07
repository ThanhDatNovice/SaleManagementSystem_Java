package salesManager;

import java.util.ArrayList;

public class store {
    //khởi tạo danh sách sản phẩm

    private static ArrayList<product> products = new ArrayList<>();

    //method

    public static ArrayList<product> getProducts() {
        return products;
    }

    public void addProductToStore(product pd) {
        products.add(pd);
    }
    public void deleteProductToStore(product pd) {
        products.remove(pd);
    }

    public static void ShowListProductsOfStore() {
        if (products.isEmpty()) {
                System.out.println("There are no products in the store");
        }else {
            for(product i : products){
                System.out.println(i.InformationProduct());
            }
        }

    }

}
