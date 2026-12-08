package ro.uvt.info.festivalmanager.models;

import jakarta.persistence.Entity;

@Entity
public class StageBanner extends Element {
    private String imageUrl;

    public StageBanner() {}

    public StageBanner(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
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
        visitor.visitStageBanner(this);
    }
}