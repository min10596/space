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
public class SignupController {

    private final UserRepository userRepository;

    // 회원가입 화면
    @GetMapping("/signup")
    public String signupForm() {
        return "signup";
    }

    // 아이디 중복 확인
    @ResponseBody
    @GetMapping("/check-username")
    public String checkUsername(@RequestParam String username) {

        User user = userRepository.findByUsername(username);
        if (user != null) {
            return "duplicate";  // 이미 존재
        }
        return "ok"; // 사용 가능
    }

    // 회원가입 처리
    @PostMapping("/signup")
    public String signupProcess(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam(name="passwordCheck") String password2,
            @RequestParam String name,
            @RequestParam(name="birthYear") String year,
            @RequestParam(name="birthMonth") String month,
            @RequestParam(name="birthDay") String day,
            @RequestParam String phone,
            @RequestParam String email,
            Model model
    )

    {

        // 비밀번호 불일치
        if (!password.equals(password2)) {
            model.addAttribute("error", "비밀번호가 일치하지 않습니다.");
            return "signup";
        }

        // 아이디 중복 체크
        if (userRepository.findByUsername(username) != null) {
            model.addAttribute("error", "이미 사용 중인 아이디입니다.");
            return "signup";
        }

        // 사용자 정보 저장
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setName(name);
        user.setBirthYear(year);
        user.setBirthMonth(month);
        user.setBirthDay(day);
        user.setPhone(phone);
        user.setEmail(email);

        userRepository.save(user);

        return "redirect:/login";
    }
}
