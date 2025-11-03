/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;

/**
 *
 * @author Gayathri Nayananjali
 */
public abstract class User implements Serializable {

    private final String userName;
    private String password;
    private String fullName;

    public User(String userName, String password, String fullName) {

        this.userName = userName;
        this.password = password;
        this.fullName = fullName;
    }

    /**
     *
     * @return
     */
    @Override
    public String toString() {
        return "gayathri"; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public abstract String getUserRole();

}
