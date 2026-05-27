package nl.novi.springboothuiswerkles1.mapper;
import nl.novi.springboothuiswerkles1.dto.GenreRequestDto;
import nl.novi.springboothuiswerkles1.dto.GenreResponseDto;
import nl.novi.springboothuiswerkles1.entities.GenreEntity;
import org.springframework.stereotype.Component;

@Component
public class GenreMapper {

    public GenreEntity toEntity(GenreRequestDto dto){
        GenreEntity entity = new GenreEntity();
        entity.setName(dto.name());
        entity.setDescription(dto.description());
        return entity;
    }

    public GenreResponseDto toDTO(GenreEntity entity){
        GenreResponseDto dto = new GenreResponseDto(
                entity.getId(),
                entity.getName(),
                entity.getDescription()
        );
                return dto;
    }
    public void updateEntityFromDto(GenreRequestDto dto, GenreEntity entity){
        entity.setName(dto.name());
        entity.setDescription(dto.description());
    }

}

