/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Gayathri Nayananjali
 */
public class Manager extends Cashier {

    public Manager(String userName, String password, String fullName) {
        super(userName, password, fullName);
    }

    /**
     *
     * @return
     */
    @Override
    public String getUserRole() {
        String userRole = "Manager";
        return userRole;
    }

}
