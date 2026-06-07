package session20_bai2.ptit_cntt1_it211_session20_bai2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import session20_bai2.ptit_cntt1_it211_session20_bai2.entity.Account;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByUsername(String username);
}