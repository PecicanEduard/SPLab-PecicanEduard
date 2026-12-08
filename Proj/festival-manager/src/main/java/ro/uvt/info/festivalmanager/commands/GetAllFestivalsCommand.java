package ro.uvt.info.festivalmanager.commands;

import ro.uvt.info.festivalmanager.models.Festival;
import ro.uvt.info.festivalmanager.services.FestivalsService;

import java.util.List;

public class GetAllFestivalsCommand implements Command<List<Festival>> {
    private final FestivalsService service;

    public GetAllFestivalsCommand(FestivalsService service) {
        this.service = service;
    }

    @Override
    public List<Festival> execute() {
        return service.getAllFestivals();
    }
}