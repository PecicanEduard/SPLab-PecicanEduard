package ro.uvt.info.festivalmanager.persistence;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ro.uvt.info.festivalmanager.models.Festival;

import java.util.List;

@Component
public class FestivalsRepositoryAdapter implements CrudRepository<Festival, Long> {

    private final FestivalsRepository springFestivalsRepository;

    @Autowired
    public FestivalsRepositoryAdapter(FestivalsRepository springFestivalsRepository) {
        this.springFestivalsRepository = springFestivalsRepository;
    }

    @Override
    public Festival save(Festival entity) {
        return springFestivalsRepository.save(entity);
    }

    @Override
    public Festival findById(Long id) {
        return springFestivalsRepository.findById(id).orElse(null);
    }

    @Override
    public List<Festival> findAll() {
        return springFestivalsRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        springFestivalsRepository.deleteById(id);
    }
}