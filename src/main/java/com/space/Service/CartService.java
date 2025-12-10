package com.space.Service;

import com.space.Entity.Product;
import com.space.Repository.ProductRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {

    private final ProductRepository productRepository;

    public void addItem(String id, HttpSession session) {

        List<Product> cart = (List<Product>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<>();
        }

        Product product = productRepository.getProduct(id);
        if (product != null) {
            cart.add(product);
        }

        session.setAttribute("cart", cart);
    }

    public List<Product> getItems(HttpSession session) {
        List<Product> cart = (List<Product>) session.getAttribute("cart");
        return cart == null ? new ArrayList<>() : cart;
    }

    public void removeItem(int index, HttpSession session) {
        List<Product> cart = (List<Product>) session.getAttribute("cart");
        if (cart != null && index >= 0 && index < cart.size()) {
            cart.remove(index);
        }
        session.setAttribute("cart", cart);
    }
}
