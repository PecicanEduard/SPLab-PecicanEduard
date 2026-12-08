package ro.uvt.info.festivalmanager.visitors;

import ro.uvt.info.festivalmanager.models.*;

import java.util.LinkedHashMap;
import java.util.Map;

public class SummaryVisitor implements Visitor {
    private int totalStages = 0;
    private int totalPerformances = 0;
    private int totalDurationMinutes = 0;
    private double totalBudget = 0.0;
    private int totalBanners = 0;
    private int totalTechSpecs = 0;

    @Override
    public void visitFestival(Festival festival) {}

    @Override
    public void visitStage(Stage stage) {
        totalStages++;
    }

    @Override
    public void visitPerformance(Performance performance) {
        totalPerformances++;
        totalDurationMinutes += performance.getDurationMinutes();
        totalBudget += performance.getCost();
    }

    @Override
    public void visitStageBanner(StageBanner banner) {
        totalBanners++;
    }

    @Override
    public void visitBannerProxy(BannerProxy bannerProxy) {
        totalBanners++;
    }

    @Override
    public void visitTechSpec(TechSpec techSpec) {
        totalTechSpecs++;
    }

    public Map<String, Object> getSummary() {
        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("totalStages", totalStages);
        summary.put("totalPerformances", totalPerformances);
        summary.put("totalDurationMinutes", totalDurationMinutes);
        summary.put("totalBudget", totalBudget);
        summary.put("totalBanners", totalBanners);
        summary.put("totalTechSpecs", totalTechSpecs);
        return summary;
    }
}