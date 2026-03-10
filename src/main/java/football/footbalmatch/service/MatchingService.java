package football.footbalmatch.service;

import football.footbalmatch.domain.GameApplication;
import football.footbalmatch.domain.Matching;
import football.footbalmatch.domain.Member;
import football.footbalmatch.domain.status.ApplyStatus;
import football.footbalmatch.repository.ApplicationRepository;
import football.footbalmatch.repository.MatchingRepository;
import football.footbalmatch.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class MatchingService {

    private final MatchingRepository matchingRepository;
    private final MemberRepository memberRepository;
    private final ApplicationRepository applicationRepository;


    public Long applyGuest(Long gameApplicationId, Long guestMemberId) {
        GameApplication getApplication = applicationRepository.findOne(gameApplicationId);
        if (getApplication.getStatus() == ApplyStatus.MATCHED) {
            throw new IllegalStateException("매칭된 게임입니다.");
        }

        Member guestMember = memberRepository.findOne(guestMemberId);
        Matching matching = Matching.createMatching(getApplication, guestMember);
        matchingRepository.save(matching);
        return matching.getId();
    }
}
