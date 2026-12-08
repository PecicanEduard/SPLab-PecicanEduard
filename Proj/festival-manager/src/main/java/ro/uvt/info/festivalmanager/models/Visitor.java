package ro.uvt.info.festivalmanager.models;

public interface Visitor {
    void visitFestival(Festival festival);
    void visitStage(Stage stage);
    void visitPerformance(Performance performance);
    void visitStageBanner(StageBanner banner);
    void visitBannerProxy(BannerProxy bannerProxy);
    void visitTechSpec(TechSpec techSpec);
}