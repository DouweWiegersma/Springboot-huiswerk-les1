package nl.novi.springboothuiswerkles1.entities;
import jakarta.persistence.*;



@Entity
@Table(name = "genres")
public class GenreEntity extends BaseEntity {

    private String name;
    private String description;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
