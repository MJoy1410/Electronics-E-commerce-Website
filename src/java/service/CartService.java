/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Trần Minh Tuấn
 */
public class CartService {

    public Map<String, Integer> getCart(Map<String, Integer> cart) {

        if (cart == null) {
            cart = new HashMap<>();
        }

        return cart;
    }

    public void addToCart(Map<String, Integer> cart, String productId) {

        cart.put(productId, cart.getOrDefault(productId, 0) + 1);
    }

    public void removeItem(Map<String, Integer> cart, String productId) {

        cart.remove(productId);
    }

    public void updateQuantity(Map<String, Integer> cart, String productId, int quantity) {

        if (quantity <= 0) {
            cart.remove(productId);
        } else {
            cart.put(productId, quantity);
        }
    }

    public void clearCart(Map<String, Integer> cart) {

        cart.clear();
    }
}
