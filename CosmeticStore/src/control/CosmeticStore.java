/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import java.util.ArrayList;
import model.Cashier;
import model.Manager;
import model.Product;
import model.User;
import view.Login;

/**
 *
 * @author Gayathri Nayananjali
 */
public class CosmeticStore {

    private static final DataStore dataStore = new FileStore();

    private static ArrayList<User> users;
    //private static User[] users;  //pass the array
    private static User loginUser; //loginuser variable

    private static ArrayList<Product> products;

    public CosmeticStore() {

    }

    public static DataStore getDataStore() {
        return dataStore;

    }

    public static User getLoginUser() {
        return loginUser;
    }

    public static ArrayList<User> getUsers() {
        return users;
    }

    public static ArrayList<Product> getProducts() {
        return products;
    }

    public static boolean addUsers(User user) {
        users.add(user);
        try {
            dataStore.saveUsersToFile(users);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    public static boolean addProducts(Product product) {
        products.add(product);
        try {
            dataStore.saveProductsToFile(products);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    public static boolean login(String username, String password) {

        for (User user : users) {
            if (user.getUserName().equals(username) && user.getPassword().equals(password)) {
                loginUser = user;
                return true;
            }
        }
        return false;

    }

    public static void logout() {
        loginUser = null;

    }

    private static void initializeUsers() throws Exception {
        users = new ArrayList<User>();
        users.add(new Manager("Gayathri", "G123", "Gayathri Nayananjalee"));
        users.add(new Manager("Ama", "A123", "Ama Weerasinghe"));
        users.add(new Cashier("Chalani", "C123", "Chalani Silva"));
        users.add(new Cashier("Sachin", "S123", "Sachin Perera"));
        dataStore.saveUsersToFile(users);
    }

    private static void initializeProducts() throws Exception {

        products = new ArrayList<Product>();
        products.add(0, new Product(1, "Glory Plus", "Shampoo", "Glorial", 990.00, 50));
        products.add(1, new Product(2, "Glory new", "Shampoo", "Glorial", 1000.00, 50));
        products.add(2, new Product(3, "Keratin therapy for dry hair", "Shampoo", "Isha", 1300.00, 100));
        products.add(3, new Product(4, "Keratin therapy for oily hair", "Shampoo", "Isha", 1360.00, 100));
        products.add(4, new Product(5, "Coloured hair shampoo", "Shampoo", "Isha", 2200.00, 150));
        products.add(5, new Product(6, "Straight hair shampoo", "Shampoo", "Isha", 2500.00, 200));
        products.add(6, new Product(7, "Glory for dry hair", "Conditioner", "Glorial", 2200.00, 200));
        products.add(7, new Product(8, "Glory for oily hair", "Conditioner", "Glorial", 2250.00, 200));
        products.add(8, new Product(9, "Strawberry facewash", "Face wash", "Isha", 1700.00, 500));
        products.add(9, new Product(10, "Green graps facewash", "Face wash", "Isha", 1685.00, 500));
        products.add(10, new Product(11, "Cucumber facewash", "Face wash", "Isha", 1500.00, 500));
        products.add(11, new Product(12, "Aloe facewash", "Face wash", "Ami", 1550.00, 450));
        products.add(12, new Product(13, "Papaya facewash", "Face wash", "Ami", 1500.00, 300));
        products.add(13, new Product(14, "Red Rose", "Body lotion", "Isha", 3200.00, 300));
        products.add(14, new Product(15, "Lavendar", "Body lotion", "Isha", 3300.00, 250));
        products.add(15, new Product(16, "Saffron", "Body lotion", "Isha", 4300.00, 200));
        products.add(16, new Product(17, "Jesmine", "Perfume", "Alice", 3300.00, 400));
        products.add(17, new Product(18, "Rose", "Perfume", "Alice", 4400.00, 400));
        products.add(18, new Product(19, "Lavendar", "Perfume", "Alice", 3895.00, 300));
        products.add(19, new Product(20, "Lilly", "Perfume", "Alice", 3400.00, 250));

        dataStore.saveProductsToFile(products);
    }

    public static void main(String[] args) throws Exception {
        try {
            users = dataStore.readUsersFromFile();
            //System.out.println("L"+users.length);
        } catch (Exception ex) {
            System.out.println("Read users from file failed");
            //ex.printStackTrace();
        }

        // If no users found in file, create some random users
        if (users == null) {
            initializeUsers();

        }

        try {
            products = dataStore.readProductsFromFile();
            //System.out.println("L"+users.length);
        } catch (Exception ex) {
            System.out.println("Read products from file failed");
            //ex.printStackTrace();
        }

        // If no users found in product, create some random users
        if (products == null) {
            //products = new ArrayList<>();
            initializeProducts();
        }

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new Login().setVisible(true);

        });
    }

}
