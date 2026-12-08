package ro.uvt.info.festivalmanager.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ro.uvt.info.festivalmanager.commands.*;
import ro.uvt.info.festivalmanager.models.Element;
import ro.uvt.info.festivalmanager.models.Festival;
import ro.uvt.info.festivalmanager.models.Stage;
import ro.uvt.info.festivalmanager.observers.FestivalSubject;
import ro.uvt.info.festivalmanager.services.FestivalsService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/festivals")
public class FestivalsController {

    private final FestivalsService festivalsService;
    private final FestivalSubject festivalSubject;

    @Autowired
    public FestivalsController(FestivalsService festivalsService, FestivalSubject festivalSubject) {
        this.festivalsService = festivalsService;
        this.festivalSubject = festivalSubject;
    }

    @GetMapping
    public List<Festival> getAllFestivals() {
        return new GetAllFestivalsCommand(festivalsService).execute();
    }

    @GetMapping("/{id}")
    public Festival getFestival(@PathVariable Long id) {
        return new GetFestivalCommand(festivalsService, id).execute();
    }

    @PostMapping
    public Festival createFestival(@RequestBody Festival festival) {
        Festival created = new CreateFestivalCommand(festivalsService, festival).execute();
        if (created != null) {
            festivalSubject.notifyObservers("Festival created: [" + created.getId() + "] " + created.getName());
        }
        return created;
    }

    @PostMapping("/{id}/stages")
    public Festival addStage(@PathVariable Long id, @RequestBody Stage stage) {
        Festival updated = new AddStageCommand(festivalsService, id, stage.getTitle()).execute();
        if (updated != null) {
            festivalSubject.notifyObservers("Stage '" + stage.getTitle() + "' added to Festival #" + id);
        }
        return updated;
    }

    @PostMapping("/{id}/stages/{stageId}/elements")
    public Festival addElementToStage(@PathVariable Long id, @PathVariable Long stageId, @RequestBody Element element) {
        Festival updated = new AddElementToStageCommand(festivalsService, id, stageId, element).execute();
        if (updated != null) {
            festivalSubject.notifyObservers("New element added to Stage #" + stageId + " (Festival #" + id + ")");
        }
        return updated;
    }

    @GetMapping("/{id}/view")
    public List<String> viewLineup(@PathVariable Long id) {
        return new ViewLineupCommand(festivalsService, id).execute();
    }

    @GetMapping("/{id}/summary")
    public Map<String, Object> getSummary(@PathVariable Long id) {
        return new GetSummaryCommand(festivalsService, id).execute();
    }

    @DeleteMapping("/{id}")
    public String deleteFestival(@PathVariable Long id) {
        String res = new DeleteFestivalCommand(festivalsService, id).execute();
        festivalSubject.notifyObservers(res);
        return res;
    }
}