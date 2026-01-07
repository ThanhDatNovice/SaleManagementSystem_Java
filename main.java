package salesManager;

import managerSystem.manager;

import java.util.ArrayList;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        // create store to include products
        store newStore = new store();

        // tạo cho cua hang 1 số sản phẩm mặc định
        product sp1 = new food("phở", "100", 50000, 50);
        product sp2 = new food("bánh mì", "101", 20000, 100);
        product sp3 = new food("bánh canh", "102", 30000, 40);
        product sp4 = new food("Hủ tếu", "103", 30000, 40);
        product sp5 = new food("Mì ly", "104", 15000, 40);
        product sp6 = new water("sting", "200", 15000, 150);
        product sp7 = new water("C2", "201", 12000, 100);
        product sp8 = new water("7 Up", "202", 15000, 100);
        product sp9 = new water("Trà sữa", "203", 20000, 30);
        product sp10 = new water("Cà phê", "204", 18000, 30);
        product sp11 = new water("Cà phê sữa", "205", 22000, 30);

        newStore.addProductToStore(sp1);
        newStore.addProductToStore(sp2);
        newStore.addProductToStore(sp3);
        newStore.addProductToStore(sp4);
        newStore.addProductToStore(sp5);
        newStore.addProductToStore(sp6);
        newStore.addProductToStore(sp7);
        newStore.addProductToStore(sp8);
        newStore.addProductToStore(sp9);
        newStore.addProductToStore(sp10);
        newStore.addProductToStore(sp11);

        //list lưu danh sách khách hàng
        ArrayList<person> customersList = new ArrayList<>();

        //list lưu danh sách nhân viên
        ArrayList<person> staffList = new ArrayList<>();

        int loop = 1;
        do{
            System.out.println("What do you want to shopping? (yes/no)");
            System.out.print("Enter your choice: ");

            String choice = new Scanner(System.in).nextLine();
            boolean choose;
            if(choice.equalsIgnoreCase("yes") ||  choice.equalsIgnoreCase("y") ||  choice.equalsIgnoreCase("1")){
                choose = true;
            } else if (choice.equalsIgnoreCase("no") || choice.equalsIgnoreCase("n") || choice.equalsIgnoreCase("0")) {
                choose = false;
            }else{
                System.out.println("Invalid choice =(");
                return;
            }

            person user = null;
            if(choose) {
                System.out.println("Enter your ID:  ");

                String ID = new Scanner(System.in).nextLine();
                user = person.CheckIdPersonInList(ID, customersList);
                if(user == null) {
                    user = new customer(ID);
                    customersList.add(user);
                }
                System.out.println("Hello " + user.getName() + " Welcome to our store");
                user.mainPage(newStore);

            }else {
                System.out.println("Enter your ID:  ");

                String ID = new Scanner(System.in).nextLine();
                user = person.CheckIdPersonInList(ID, staffList);
                if(user == null) {
                    user = new Staff(ID, 2);
                    staffList.add(user);
                }
                System.out.println("Hello " + user.getName() + " Welcome to our System store");
                user.mainPage(newStore);
            }
        }while(loop==1);

    }
}
