package ro.uvt.info.festivalmanager.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Stage extends Element {
    private String title;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Element> children = new ArrayList<>();

    public Stage() {}

    public Stage(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Element> getChildren() {
        return children;
    }

    @Override
    public void add(Element element) {
        if (element.getParent() != null) {
            throw new IllegalArgumentException("Element already belongs to another stage");
        }
        element.setParent(this);
        children.add(element);
    }

    @Override
    public void remove(Element element) {
        children.remove(element);
        element.setParent(null);
    }

    @Override
    public Element get(int index) {
        return children.get(index);
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitStage(this);
        for (Element child : children) {
            child.accept(visitor);
        }
    }
}