package football.footbalmatch.repository;

import football.footbalmatch.domain.GameApplication;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ApplicationRepository {

    private final EntityManager em;

    public void save(GameApplication application) {
        if (application.getId() == null) {
            em.persist(application);
        } else  {
            em.merge(application);
        }
    }

    public GameApplication findOne(Long id) {
        return em.find(GameApplication.class, id);
    }

    public List<GameApplication> findAll() {
        return em.createQuery("select a from GameApplication a", GameApplication.class)
                .getResultList();
    }


}
