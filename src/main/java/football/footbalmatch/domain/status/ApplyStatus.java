package football.footbalmatch.domain.status;

public enum ApplyStatus {
    OPEN, //모집중(신청가능)
    MATCHED, //매칭 확정(신청막기)
    CLOSED, //공고 취소
    CANCELED //경기 마감
}
