/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import model.Product;
import model.User;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

/**
 *
 * @author Gayathri Nayananjali
 */
public class FileStore extends DataStore {

    private static final String USERS_FILE = "users.dat";
    private static final String PRODUCTS_FILE = "products.dat";

    @Override
    public void saveUsersToFile(ArrayList<User> users) throws IOException {
        try (ObjectOutputStream usersFileOut = new ObjectOutputStream(new FileOutputStream(USERS_FILE))) {

            usersFileOut.writeObject(users);//file out to write
        }
    }

    @Override
    public ArrayList<User> readUsersFromFile() throws IOException, ClassNotFoundException {
        try (ObjectInputStream usersFileIn = new ObjectInputStream(new FileInputStream(USERS_FILE))) {
            return (ArrayList<User>) usersFileIn.readObject();//file in to read
        } catch (FileNotFoundException e) {
            // File not found, likely first run of the application. Return null.
            return null;
        }

    }

    @Override
    public void saveProductsToFile(ArrayList<Product> products) throws IOException {
        try (ObjectOutputStream productsFileOut = new ObjectOutputStream(new FileOutputStream(PRODUCTS_FILE))) {

            productsFileOut.writeObject(products);//file out to write
        }
    }

    @Override
    public ArrayList<Product> readProductsFromFile() throws IOException, ClassNotFoundException {
        try (ObjectInputStream productsFileIn = new ObjectInputStream(new FileInputStream(PRODUCTS_FILE))) {
            return (ArrayList<Product>) productsFileIn.readObject();//file in to read
        } catch (FileNotFoundException e) {
            // File not found, likely first run of the application. Return null.
            return null;
        }

    }

}
