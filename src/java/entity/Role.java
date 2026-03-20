/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author Trần Minh Tuấn
 */
public final class Role {

    public static final int ADMIN = 1;
    public static final int STAFF = 2;
    public static final int USER = 0;

    private Role() {
    }

    public static boolean isValid(int role) {
        return role == ADMIN || role == USER || role == STAFF;
    }

    public static boolean isAdmin(int role) {
        return role == ADMIN;
    }

    public static boolean isUser(int role) {
        return role == USER;
    }

    public static boolean isStaff(int role) {
        return role == STAFF;
    }

    public static boolean isEmployee(int role) {
        return role == ADMIN || role == STAFF;
    }

    public static boolean canManageAccounts(Accounts a) {
        return Role.isAdmin(a.getRoleInSystem());
    }

    public static boolean canManageProducts(Accounts a) {
        return Role.isAdmin(a.getRoleInSystem());
    }
}
