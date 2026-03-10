package football.footbalmatch.repository;

import football.footbalmatch.domain.Game;
import football.footbalmatch.domain.GameApplication;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class GameRepository {

    private final EntityManager em;

    public void save(Game game) {
        if (game.getId() == null) {
            em.persist(game);
        } else {
            em.merge(game);
        }
    }

    public Game findOne(Long id) {
        return em.find(Game.class, id);
    }

    public List<Game> findAll() {
        return em.createQuery("select a from Game a", Game.class).getResultList();
    }

}
