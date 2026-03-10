package football.footbalmatch.service;

import football.footbalmatch.domain.Game;
import football.footbalmatch.domain.GameApplication;
import football.footbalmatch.domain.Matching;
import football.footbalmatch.domain.Member;
import football.footbalmatch.domain.status.ApplyStatus;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class MatchingServiceTest {


    @Test
    @DisplayName("매칭")
    void createMatching() {

        //given
        Member member = new Member();
        member.setId(1L);
        Game game = Game.createGame(member, "game1", "field1");
        GameApplication gameApplication = GameApplication.createApplication(member, game);

        //when
        Matching matching = Matching.createMatching(gameApplication, member);

        //then
        assertEquals(ApplyStatus.MATCHED, gameApplication.getStatus(), "matching 생성시 신청서 상태는 matched");
    }
}