package com.space.Controller;

import com.space.Entity.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/space")
    public String home(HttpSession session, Model model) {

        User loginUser = (User) session.getAttribute("loginUser");

        if (loginUser != null) {
            model.addAttribute("loginName", loginUser.getName());
        }

        return "index";
    }
}
