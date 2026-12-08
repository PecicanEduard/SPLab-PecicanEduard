package ro.uvt.info.festivalmanager.commands;

import ro.uvt.info.festivalmanager.models.Element;
import ro.uvt.info.festivalmanager.models.Festival;
import ro.uvt.info.festivalmanager.services.FestivalsService;

public class AddElementToStageCommand implements Command<Festival> {
    private final FestivalsService service;
    private final Long festivalId;
    private final Long stageId;
    private final Element element;

    public AddElementToStageCommand(FestivalsService service, Long festivalId, Long stageId, Element element) {
        this.service = service;
        this.festivalId = festivalId;
        this.stageId = stageId;
        this.element = element;
    }

    @Override
    public Festival execute() {
        return service.addElementToStage(festivalId, stageId, element);
    }
}