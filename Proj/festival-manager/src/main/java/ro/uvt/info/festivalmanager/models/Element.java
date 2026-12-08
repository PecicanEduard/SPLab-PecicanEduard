package ro.uvt.info.festivalmanager.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Stage.class, name = "stage"),
        @JsonSubTypes.Type(value = Performance.class, name = "performance"),
        @JsonSubTypes.Type(value = BannerProxy.class, name = "banner"),
        @JsonSubTypes.Type(value = TechSpec.class, name = "techSpec")
})
public abstract class Element {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Transient
    @JsonIgnore
    private Element parent = null;

    public Long getId() {
        return id;
    }

    public Element getParent() {
        return parent;
    }

    public void setParent(Element parent) {
        this.parent = parent;
    }

    public abstract void add(Element element);
    public abstract void remove(Element element);
    public abstract Element get(int index);
    public abstract void accept(Visitor visitor);
}