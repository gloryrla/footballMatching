package football.footbalmatch.domain;

import football.footbalmatch.domain.status.ApplyStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 경기 성사 엔티티
 */
@Entity
@Getter @Setter
public class Matching {

    @Id
    @GeneratedValue
    @Column(name = "matching_id")
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "game_application_id", unique = true)
    private GameApplication gameApplication;   // 공고 올린 쪽

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "guest_member_id", unique = true)
    private Member guestMember;  // 신청해서 붙은 쪽

    /**
     * 경기 성사 생성 메서드
     */
    public static Matching createMatching(GameApplication gameApplication, Member guestMember) {
        Matching matching = new Matching();
        matching.setGameApplication(gameApplication);
        matching.setGuestMember(guestMember);

        //매칭 생성시 application matched 변경
        gameApplication.setStatus(ApplyStatus.MATCHED);

        return matching;
    }

}
