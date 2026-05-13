package nl.novi.springboothuiswerkles1.entities;

import jakarta.persistence.*;

import java.time.LocalDate;


// Deze class is een basisklasse voor al je entities
@MappedSuperclass
public class BaseEntity {

    //  Deze class zelf is geen entity/tabel,
//  maar haar velden worden geërfd door andere entities
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate editDate;
    private LocalDate createDate;

    //  @PrePersist is een Hibernate lifecycle hook.
//  Deze methode wordt automatisch aangeroepen
//  vlak voordat een nieuwe entity wordt opgeslagen in de database.
//
//  Dus vóór een SQL INSERT.
    @PrePersist
    public void prePersist(){
         createDate = LocalDate.now();
    }


    //  @PreUpdate is ook een Hibernate lifecycle hook.
//  Deze methode wordt automatisch aangeroepen
//  vlak voordat een bestaande entity wordt bijgewerkt.
//
//  Dus vóór een SQL UPDATE.
//
//  Als een entity die van Base erft wordt aangepast,
//  wordt editDate automatisch op vandaag gezet.
    @PreUpdate
    public void preUpdate(){
        editDate = LocalDate.now();
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDate getEditDate() {
        return editDate;
    }

    public void setEditDate(LocalDate editDate) {
        this.editDate = editDate;
    }

    public LocalDate getCreateDate() {
        return createDate;
    }

    public void setCreateDate(LocalDate createDate) {
        this.createDate = createDate;
    }
}
