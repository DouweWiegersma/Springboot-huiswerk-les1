package nl.novi.springboothuiswerkles1.entities;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "Publisher")
public class PublisherEntity extends BaseEntity {

    private LocalDate createDate;
    private LocalDate editDate;
    private String address;
    private String contactDetails;
    private String name;

    @Override
    public LocalDate getCreateDate() {
        return createDate;
    }

    @Override
    public void setCreateDate(LocalDate createDate) {
        this.createDate = createDate;
    }

    @Override
    public LocalDate getEditDate() {
        return editDate;
    }

    @Override
    public void setEditDate(LocalDate editDate) {
        this.editDate = editDate;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContactDetails() {
        return contactDetails;
    }

    public void setContactDetails(String contactDetails) {
        this.contactDetails = contactDetails;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
