package session20_bai2.ptit_cntt1_it211_session20_bai2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import session20_bai2.ptit_cntt1_it211_session20_bai2.entity.Artwork;

public interface ArtworkRepository extends JpaRepository<Artwork, Long> {
}