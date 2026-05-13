package nl.novi.springboothuiswerkles1.dto;

import jakarta.validation.constraints.NotBlank;

public class PublisherDTO {


    private Long id;
    @NotBlank(message = "must not be blank")
    private String name;
    private String address;
    private String contactDetails;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
}
