package com.space.Controller;

import com.space.Entity.User;
import com.space.Repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class LoginController {

    private final UserRepository userRepository;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String loginProcess(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model
    ) {

        if (username.isEmpty() || password.isEmpty()) {
            model.addAttribute("error", "아이디와 비밀번호를 입력해주세요.");
            return "login";
        }

        User user = userRepository.findByUsername(username);

        if (user == null || !user.getPassword().equals(password)) {
            model.addAttribute("error", "아이디 또는 비밀번호가 일치하지 않습니다.");
            return "login";
        }

        // 로그인 성공 → 세션에 저장
        session.setAttribute("loginUser", user);

        return "redirect:/space";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/space";
    }
}
