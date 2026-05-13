package nl.novi.springboothuiswerkles1.mapper;

import nl.novi.springboothuiswerkles1.dto.PublisherDTO;
import nl.novi.springboothuiswerkles1.entities.PublisherEntity;
import org.springframework.stereotype.Component;

@Component
public class PublisherMapper {

    public PublisherDTO toDto(PublisherEntity publisherEntity) {
        PublisherDTO dto = new PublisherDTO();
        dto.setId(publisherEntity.getId());
        dto.setName(publisherEntity.getName());
        dto.setContactDetails(publisherEntity.getContactDetails());
        dto.setAddress(publisherEntity.getAddress());
        return dto;
    }

    public PublisherEntity toEntity(PublisherDTO publisherDTO){
        PublisherEntity entity = new PublisherEntity();
        entity.setAddress(publisherDTO.getAddress());
        entity.setContactDetails(publisherDTO.getContactDetails());
        entity.setName(publisherDTO.getName());
        return entity;
    }

    public void update(PublisherEntity entity, PublisherDTO dto){
            entity.setName(dto.getName());
            entity.setAddress(dto.getAddress());
            entity.setContactDetails(dto.getContactDetails());
    }
}
