package ro.uvt.info.festivalmanager.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Festival {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String location;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Element> content = new ArrayList<>();

    public Festival() {}

    public Festival(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public List<Element> getContent() {
        return content;
    }

    public void addContent(Element element) {
        this.content.add(element);
    }

    public void accept(Visitor visitor) {
        visitor.visitFestival(this);
        for (Element element : content) {
            element.accept(visitor);
        }
    }
}