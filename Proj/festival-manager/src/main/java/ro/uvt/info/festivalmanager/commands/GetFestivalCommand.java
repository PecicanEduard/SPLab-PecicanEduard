package ro.uvt.info.festivalmanager.commands;

import ro.uvt.info.festivalmanager.models.Festival;
import ro.uvt.info.festivalmanager.services.FestivalsService;

public class GetFestivalCommand implements Command<Festival> {
    private final FestivalsService service;
    private final Long id;

    public GetFestivalCommand(FestivalsService service, Long id) {
        this.service = service;
        this.id = id;
    }

    @Override
    public Festival execute() {
        return service.getFestival(id);
    }
}