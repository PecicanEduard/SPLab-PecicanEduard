package ro.uvt.info.festivalmanager.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.uvt.info.festivalmanager.models.*;
import ro.uvt.info.festivalmanager.persistence.CrudRepository;
import ro.uvt.info.festivalmanager.visitors.RenderLineupVisitor;
import ro.uvt.info.festivalmanager.visitors.SummaryVisitor;

import java.util.List;
import java.util.Map;

@Service
public class FestivalsService {

    private final CrudRepository<Festival, Long> festivalsRepository;

    @Autowired
    public FestivalsService(CrudRepository<Festival, Long> festivalsRepository) {
        this.festivalsRepository = festivalsRepository;
    }

    public List<Festival> getAllFestivals() {
        return festivalsRepository.findAll();
    }

    public Festival getFestival(Long id) {
        return festivalsRepository.findById(id);
    }

    public Festival createFestival(Festival festival) {
        return festivalsRepository.save(festival);
    }

    public Festival addStage(Long festivalId, String stageTitle) {
        Festival festival = festivalsRepository.findById(festivalId);
        if (festival == null) {
            return null;
        }
        festival.addContent(new Stage(stageTitle));
        return festivalsRepository.save(festival);
    }

    public Festival addElementToStage(Long festivalId, Long stageId, Element element) {
        Festival festival = festivalsRepository.findById(festivalId);
        if (festival == null) {
            return null;
        }
        Stage targetStage = findStageRecursive(festival.getContent(), stageId);
        if (targetStage == null) {
            return null;
        }
        targetStage.add(element);
        return festivalsRepository.save(festival);
    }

    public List<String> viewLineup(Long festivalId) {
        Festival festival = festivalsRepository.findById(festivalId);
        if (festival == null) {
            return List.of("Festival not found");
        }
        RenderLineupVisitor visitor = new RenderLineupVisitor();
        festival.accept(visitor);
        return visitor.getRenderedLines();
    }

    public Map<String, Object> getSummary(Long festivalId) {
        Festival festival = festivalsRepository.findById(festivalId);
        if (festival == null) {
            return Map.of("error", "Festival not found");
        }
        SummaryVisitor visitor = new SummaryVisitor();
        festival.accept(visitor);
        return visitor.getSummary();
    }

    public String deleteFestival(Long id) {
        festivalsRepository.deleteById(id);
        return "Festival with id " + id + " deleted";
    }

    private Stage findStageRecursive(List<Element> elements, Long stageId) {
        for (Element el : elements) {
            if (el instanceof Stage stage) {
                if (stage.getId() != null && stage.getId().equals(stageId)) {
                    return stage;
                }
                Stage found = findStageRecursive(stage.getChildren(), stageId);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }
}