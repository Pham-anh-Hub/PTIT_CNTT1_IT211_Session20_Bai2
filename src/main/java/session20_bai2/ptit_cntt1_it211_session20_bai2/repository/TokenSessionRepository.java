package session20_bai2.ptit_cntt1_it211_session20_bai2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import session20_bai2.ptit_cntt1_it211_session20_bai2.entity.TokenSession;

import java.util.List;
import java.util.Optional;

public interface TokenSessionRepository extends JpaRepository<TokenSession, Long> {

    Optional<TokenSession> findByRefreshTokenValue(String token);

    List<TokenSession> findAllByAccountId(Long accountId);
}