package football.footbalmatch.service;

import football.footbalmatch.domain.Game;
import football.footbalmatch.domain.GameApplication;
import football.footbalmatch.domain.Member;
import football.footbalmatch.repository.ApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository applicationRepository;


    /**
     * 게임 신청서 생성 메서드
     */
    @Transactional
    public Long createApplication(Member member, Game game) {
        GameApplication application = GameApplication.createApplication(member, game);
        applicationRepository.save(application);

        return application.getId();
    }



}
