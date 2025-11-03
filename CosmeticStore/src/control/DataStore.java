/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import model.Product;
import model.User;
import java.util.ArrayList;

/**
 *
 * @author Gayathri Nayananjali
 */
public abstract class DataStore {

    public abstract void saveUsersToFile(ArrayList<User> users) throws Exception;

    public abstract ArrayList<User> readUsersFromFile() throws Exception;

    public abstract void saveProductsToFile(ArrayList<Product> products) throws Exception;
    //file out to write

    public abstract ArrayList<Product> readProductsFromFile() throws Exception;
    //file in to read
    // File not found, likely first run of the application. Return null.

}
