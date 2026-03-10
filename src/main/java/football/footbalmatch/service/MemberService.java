package football.footbalmatch.service;

import football.footbalmatch.domain.Member;
import football.footbalmatch.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor //final이 있는 필드만 생성자를 만들어준다.
public class MemberService {


    private final MemberRepository memberRepository;

    /**
     * 회원가입
     */
    public Long join(Member member) {
        memberRepository.save(member);
        return member.getId();
    }



}
