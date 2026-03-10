package football.footbalmatch.service;


import football.footbalmatch.domain.Game;
import football.footbalmatch.domain.GameApplication;
import football.footbalmatch.domain.Member;
import football.footbalmatch.repository.ApplicationRepository;
import football.footbalmatch.repository.GameRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class GameService {

    private final GameRepository gameRepository;
    private final ApplicationRepository applicationRepository;

    public Long createGame(Member member, String title, String location) {
        Game game = Game.createGame(member, title, location);
        gameRepository.save(game);

        //게임 생성시 게임 신청서 생성
        GameApplication application = GameApplication.createApplication(member, game);
        applicationRepository.save(application);

        return game.getId();
    }

    public List<Game> findGames() {
        return gameRepository.findAll();
    }


}
