package ro.uvt.info.festivalmanager.models;

import jakarta.persistence.Entity;

@Entity
public class TechSpec extends Element {
    private String description;

    public TechSpec() {}

    public TechSpec(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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
        visitor.visitTechSpec(this);
    }
}