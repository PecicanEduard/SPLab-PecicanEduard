package ro.uvt.info.festivalmanager.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.uvt.info.festivalmanager.models.Festival;

@Repository
public interface FestivalsRepository extends JpaRepository<Festival, Long> {
}