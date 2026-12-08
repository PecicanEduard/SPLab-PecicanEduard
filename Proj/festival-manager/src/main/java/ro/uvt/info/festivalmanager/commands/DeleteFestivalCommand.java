package ro.uvt.info.festivalmanager.commands;

import ro.uvt.info.festivalmanager.services.FestivalsService;

public class DeleteFestivalCommand implements Command<String> {
    private final FestivalsService service;
    private final Long id;

    public DeleteFestivalCommand(FestivalsService service, Long id) {
        this.service = service;
        this.id = id;
    }

    @Override
    public String execute() {
        return service.deleteFestival(id);
    }
}