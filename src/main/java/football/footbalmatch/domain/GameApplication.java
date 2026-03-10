package football.footbalmatch.domain;

import football.footbalmatch.domain.status.ApplyStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * 게임 신청서 저장 엔티티
 */
@Entity
@Getter @Setter
public class GameApplication {

    @Id
    @GeneratedValue
    @Column(name = "game_application_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "game_id")
    private Game game;

    @Enumerated(EnumType.STRING)
    private ApplyStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }


    /**
     * 게임 신청서 생성 메서드
     */
    public static GameApplication createApplication(Member member, Game game) {
        GameApplication gameApplication = new GameApplication();
        gameApplication.setGame(game);
        gameApplication.setMember(member);

        return gameApplication;
    }




}
