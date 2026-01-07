package salesManager;
import java.util.ArrayList;
import java.util.Scanner;

public class Staff  extends person {

    Staff(String name, String id, int age) {
        super(name, id, age);
    }

    Staff(String id) {
        super(id);

    }

    Staff(String id, int membership) {
        super(id,membership);

    }

    @Override
    void mainPage(store shop) {
        int loopFuntion = 1;
        do {
            System.out.println("\n\n\nMain Page");
            System.out.println("1/ Check list products");
            System.out.println("2/ Add product");
            System.out.println("3/ Delete product");
            System.out.println("0/ Break out");
            System.out.println("Choose:");

            int n;
            int loopInput = 0;
            do{
                if(loopInput != 0){
                    System.out.println("Please enter a number between 0 and 3");
                }
                loopInput++;

                n = new Scanner(System.in).nextInt();

            }while(n < 0 || n > 3);

            if(n == 1){
                shop.ShowListProductsOfStore();
            }else if(n == 2){
                System.out.println("Enter \"1\" if product is type water,  else enter \"2\".");
                int type = new Scanner(System.in).nextInt();

                System.out.println("Enter product ID");
                String id = new Scanner(System.in).nextLine();

                System.out.println("Enter product Name:");
                String NameProduct = new Scanner(System.in).nextLine();

                System.out.println("Enter product Price:");
                int Price = new Scanner(System.in).nextInt();

                System.out.println("Enter product Quantity:");
                int Quantity = new Scanner(System.in).nextInt();

                product pd;
                if(type == 1){
                    pd = new water(NameProduct, id, Price, Quantity);
                }
                else{
                    pd = new food(NameProduct, id, Price, Quantity);
                }
                shop.addProductToStore(pd);
            }else if(n == 3){
                System.out.println("Enter product ID you would like to delete");
                String id = new Scanner(System.in).nextLine();

                ArrayList<product> ListProductsCopy = shop.getProducts();
                int found = 0;
                for(product i : ListProductsCopy){
                    i.InformationProduct();
                    if(i.getIdProduct().equals(id)){
//                        i.getNameProduct();
                        shop.deleteProductToStore(i);
                        System.out.println("Deleted product with ID: " + id);
                        found =1 ;
                    }
                }
                if(found == 0){
                    System.out.println("The product was not found or does not exist.");
                }
            }else  if(n == 0){
                loopFuntion = 0;
            }
        }while(loopFuntion==1);
    }
}
