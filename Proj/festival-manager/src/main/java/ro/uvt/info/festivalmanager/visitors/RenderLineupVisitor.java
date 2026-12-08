package ro.uvt.info.festivalmanager.visitors;

import ro.uvt.info.festivalmanager.models.*;

import java.util.ArrayList;
import java.util.List;

public class RenderLineupVisitor implements Visitor {
    private final List<String> lines = new ArrayList<>();

    @Override
    public void visitFestival(Festival festival) {
        lines.add("Festival: " + festival.getName() + " (" + festival.getLocation() + ")");
    }

    @Override
    public void visitStage(Stage stage) {
        lines.add("  [Stage] " + stage.getTitle());
    }

    @Override
    public void visitPerformance(Performance performance) {
        lines.add("    * Performance: " + performance.getArtistName()
                + " | " + performance.getDurationMinutes() + " mins | $" + performance.getCost());
    }

    @Override
    public void visitStageBanner(StageBanner banner) {
        lines.add("    * Banner: " + banner.getImageUrl());
    }

    @Override
    public void visitBannerProxy(BannerProxy bannerProxy) {
        StageBanner loaded = bannerProxy.loadBanner();
        lines.add("    * Banner (Proxy): " + loaded.getImageUrl());
    }

    @Override
    public void visitTechSpec(TechSpec techSpec) {
        lines.add("    * TechSpec: " + techSpec.getDescription());
    }

    public List<String> getRenderedLines() {
        return lines;
    }
}