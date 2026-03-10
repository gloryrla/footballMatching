package football.footbalmatch.repository;

import football.footbalmatch.domain.Matching;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class MatchingRepository {

    private final EntityManager em;

    public void save(Matching match) {
        if (match == null) {
            em.persist(match);
        } else {
            em.merge(match);
        }
    }

    public Matching findOne(Long id) {
        return em.find(Matching.class, id);
    }

    public List<Matching> findAll() {
        return em.createQuery("select m from Matching m", Matching.class)
                .getResultList();
    }
}
