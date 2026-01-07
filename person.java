package salesManager;

import java.util.ArrayList;
import java.util.Scanner;

abstract class person {
    protected String name;
    protected String Id;
    protected int age;
    protected int membership;// giảm 10% với vip và 20% với Svip, 30% với student và staff
    public person(String name, String Id, int age, int membership) {
        this.name = name;
        this.Id = Id;
        this.age = age;
        this.membership = membership;
    }
    public person(String name, String Id, int age) {
        this.name = name;
        this.Id = Id;
        this.age = age;
        this.membership = 2;
    }
    public person(String id) {
        System.out.println("Enter your name");
        name = new Scanner(System.in).nextLine();

        this.Id = id;

        System.out.println("Enter your age");
        age = new Scanner(System.in).nextInt();

        System.out.println("Enter your membership");
        membership = new Scanner(System.in).nextInt();

    }

    public person(String id, int membership) {
        System.out.println("Enter your name");
        name = new Scanner(System.in).nextLine();

        this.Id = id;

        System.out.println("Enter your age");
        age = new Scanner(System.in).nextInt();

        this.membership = membership;

    }

    public String getName() {
        return name;
    }

    public String getId() {
        return Id;
    }

    public int getAge() {
        return age;
    }

    public int getMembership() {
        return membership;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        Id = id;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setMembership(int membership) {
        this.membership = membership;
    }

    public String InformationPerson() {
        return "_name: " + name + ", id: " + Id + ", age: " + age + ", membership level: " + membership;
    }


    public static person CheckIdPersonInList(String id,  ArrayList<person> personlist) {
        for (person p : personlist) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }
    abstract void mainPage(store shop);
}
