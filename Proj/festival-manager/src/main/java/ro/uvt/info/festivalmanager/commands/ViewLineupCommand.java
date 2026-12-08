package ro.uvt.info.festivalmanager.commands;

import ro.uvt.info.festivalmanager.services.FestivalsService;

import java.util.List;

public class ViewLineupCommand implements Command<List<String>> {
    private final FestivalsService service;
    private final Long festivalId;

    public ViewLineupCommand(FestivalsService service, Long festivalId) {
        this.service = service;
        this.festivalId = festivalId;
    }

    @Override
    public List<String> execute() {
        return service.viewLineup(festivalId);
    }
}