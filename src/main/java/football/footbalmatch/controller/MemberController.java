package football.footbalmatch.controller;


import football.footbalmatch.domain.Member;
import football.footbalmatch.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @GetMapping("/members/new")
    public String createForm() {
        return "members/createMember";
    }

    @PostMapping("/members/new")
    public String create(Member member) {
        memberService.join(member);
        return "redirect:/";
    }
}
