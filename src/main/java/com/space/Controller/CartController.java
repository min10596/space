package com.space.Controller;

import com.space.Entity.Product;
import com.space.Service.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping
    public String cartPage(HttpSession session, Model model) {
        List<Product> items = cartService.getItems(session);
        model.addAttribute("items", items);
        return "cart";   // cart.html로 이동
    }

    @GetMapping("/add/{id}")
    @ResponseBody
    public void addToCart(@PathVariable String id, HttpSession session) {
        cartService.addItem(id, session);
    }

    @GetMapping("/remove/{index}")
    public String removeItem(@PathVariable int index, HttpSession session) {
        cartService.removeItem(index, session);
        return "redirect:/cart";
    }
}
