package kr.ac.kopo.janrendel11.Web_Project.controller;

import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.janrendel11.Web_Project.entity.Member;
import kr.ac.kopo.janrendel11.Web_Project.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @GetMapping("/register")
    public String registerForm() { return "register"; }

    @PostMapping("/register")
    public String register(Member member, Model model) {
        if (memberService.isDuplicateId(member.getId())) {
            model.addAttribute("registerError", "이미 사용 중인 아이디입니다.");
            return "register";
        }
        memberService.register(member);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginForm() { return "login"; }

    @PostMapping("/login")
    public String login(String id, String password, HttpSession session, Model model) {
        Member member = memberService.login(id, password);
        if (member != null) {
            session.setAttribute("loginMember", member);
            return "redirect:/";
        }
        model.addAttribute("loginError", "아이디 또는 비밀번호가 일치하지 않습니다.");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}