package ro.uvt.info.festivalmanager.commands;

import ro.uvt.info.festivalmanager.models.Festival;
import ro.uvt.info.festivalmanager.services.FestivalsService;

public class CreateFestivalCommand implements Command<Festival> {
    private final FestivalsService service;
    private final Festival festival;

    public CreateFestivalCommand(FestivalsService service, Festival festival) {
        this.service = service;
        this.festival = festival;
    }

    @Override
    public Festival execute() {
        return service.createFestival(festival);
    }
}