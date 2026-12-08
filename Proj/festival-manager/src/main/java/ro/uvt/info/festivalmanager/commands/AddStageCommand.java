package ro.uvt.info.festivalmanager.commands;

import ro.uvt.info.festivalmanager.models.Festival;
import ro.uvt.info.festivalmanager.services.FestivalsService;

public class AddStageCommand implements Command<Festival> {
    private final FestivalsService service;
    private final Long festivalId;
    private final String stageTitle;

    public AddStageCommand(FestivalsService service, Long festivalId, String stageTitle) {
        this.service = service;
        this.festivalId = festivalId;
        this.stageTitle = stageTitle;
    }

    @Override
    public Festival execute() {
        return service.addStage(festivalId, stageTitle);
    }
}