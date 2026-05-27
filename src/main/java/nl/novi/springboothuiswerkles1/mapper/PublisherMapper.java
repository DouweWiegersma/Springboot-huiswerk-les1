package nl.novi.springboothuiswerkles1.mapper;
import nl.novi.springboothuiswerkles1.dto.PublisherRequestDto;
import nl.novi.springboothuiswerkles1.dto.PublisherResponseDto;
import nl.novi.springboothuiswerkles1.entities.PublisherEntity;
import org.springframework.stereotype.Component;

@Component
public class PublisherMapper {

    public PublisherResponseDto toDto(PublisherEntity publisherEntity) {
        PublisherResponseDto dto = new PublisherResponseDto(
                publisherEntity.getId(),
                publisherEntity.getName(),
                publisherEntity.getContactDetails(),
                publisherEntity.getAddress()
        );
        return dto;
    }

    public PublisherEntity toEntity(PublisherRequestDto dto){
        PublisherEntity entity = new PublisherEntity();
        entity.setAddress(dto.address());
        entity.setName(dto.name());
        entity.setContactDetails(dto.contactDetails());
        return entity;
    }

    public void update(PublisherEntity entity, PublisherRequestDto dto){
            entity.setContactDetails(dto.contactDetails());
            entity.setName(dto.name());
            entity.setAddress(dto.address());
    }
}
