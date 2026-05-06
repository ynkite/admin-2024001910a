package indusw.sba.admin2024001910a.controller;

import indusw.sba.admin2024001910a.domain.Member;
import indusw.sba.admin2024001910a.repository.MemberRepository;
import indusw.sba.admin2024001910a.service.MemberService;
//import indusw.sba.admin2024001910a.service.MemberServiceImpl;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Qualifier;
//import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/members")
//@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;
//    private final MemberRepository memberRepository;
    //@Autowired // Spring 4.3 이후 생략 가능, DI(Dependency Injection) - Constructor(생성자) 활용

    public MemberController(MemberService memberService, MemberRepository memberRepository) {
        this.memberService = memberService;
//        this.memberRepository = memberRepository;
    }


    @GetMapping("/reg-form")
    public String getRegForm(Model model) {
        model.addAttribute("dto", Member.builder().build());
        return "/members/register";
    }

    @PostMapping("/register")
    public String postRegister(@ModelAttribute("dto") Member dto, Model model) {
        System.out.println(dto.getEmail());
        // new와 동일한 기능이지만, 필드를 명시적으로 지정함으로써 모호성을 줄임
        memberService.create(dto);
        model.addAttribute("dto", dto); // view에서 model에 포함된 dto 속성을 사용할 수 있도록 추가
        return "/main/index";
    }
}