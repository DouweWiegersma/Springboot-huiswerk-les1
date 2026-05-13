package nl.novi.springboothuiswerkles1.mapper;
import nl.novi.springboothuiswerkles1.dto.GenreDTO;
import nl.novi.springboothuiswerkles1.entities.GenreEntity;
import org.springframework.stereotype.Component;

@Component
public class GenreMapper {

    public GenreEntity toEntity(GenreDTO dto){
        GenreEntity entity = new GenreEntity();
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        return entity;
    }

    public GenreDTO toDTO(GenreEntity entity){
        GenreDTO dto = new GenreDTO();
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());
        dto.setId(entity.getId());
        return dto;
    }

    public void updateEntityFromDto(GenreDTO dto, GenreEntity entity) {
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
    }
}
