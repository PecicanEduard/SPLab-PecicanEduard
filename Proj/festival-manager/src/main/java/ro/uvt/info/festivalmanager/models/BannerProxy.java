package ro.uvt.info.festivalmanager.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.Transient;

@Entity
public class BannerProxy extends Element {
    private String url;

    @Transient
    @JsonIgnore
    private StageBanner realBanner;

    public BannerProxy() {}

    public BannerProxy(String url) {
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public StageBanner loadBanner() {
        if (realBanner == null) {
            realBanner = new StageBanner(url);
        }
        return realBanner;
    }

    @Override
    public void add(Element element) {}

    @Override
    public void remove(Element element) {}

    @Override
    public Element get(int index) {
        return null;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitBannerProxy(this);
    }
}