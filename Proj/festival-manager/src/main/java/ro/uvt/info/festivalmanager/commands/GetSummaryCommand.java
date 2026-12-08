package ro.uvt.info.festivalmanager.commands;

import ro.uvt.info.festivalmanager.services.FestivalsService;

import java.util.Map;

public class GetSummaryCommand implements Command {
private final FestivalsService service;
private final Long festivalId;

public GetSummaryCommand(FestivalsService service, Long festivalId) {
    this.service = service;
    this.festivalId = festivalId;
}

@Override
public Map<String, Object> execute() {
    return service.getSummary(festivalId);
}
}