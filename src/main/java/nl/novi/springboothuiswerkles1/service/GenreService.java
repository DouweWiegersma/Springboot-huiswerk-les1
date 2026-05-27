package nl.novi.springboothuiswerkles1.service;
import nl.novi.springboothuiswerkles1.dto.GenreRequestDto;
import nl.novi.springboothuiswerkles1.dto.GenreResponseDto;
import nl.novi.springboothuiswerkles1.entities.GenreEntity;
import nl.novi.springboothuiswerkles1.exceptions.RecordNotFoundException;
import nl.novi.springboothuiswerkles1.mapper.GenreMapper;
import nl.novi.springboothuiswerkles1.repositories.GenreRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class GenreService {

    private final GenreRepository genreRepository;
    private final GenreMapper genreMapper;

    public GenreService(GenreRepository genreRepository, GenreMapper genreMapper) {
        this.genreMapper = genreMapper;
        this.genreRepository = genreRepository;
    }


    public List<GenreResponseDto> findAllGenres(){
       List<GenreEntity> allEntities = genreRepository.findAll();
        return allEntities.stream().map(genreMapper::toDTO).toList();
    }

    public GenreResponseDto findGenreById(Long id){
        GenreEntity genreEntity = genreRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("Genre niet gevonden met id: " + id));
        return genreMapper.toDTO(genreEntity);
    }

    public GenreResponseDto createGenre(GenreRequestDto genreDTO){
        if(genreDTO == null){
            throw new IllegalArgumentException("Genre input mag niet leeg zijn");
        } else{
        GenreEntity genreEntity = genreMapper.toEntity(genreDTO);
        GenreEntity newEntity = genreRepository.save(genreEntity);
        return genreMapper.toDTO(newEntity);
    }}


    public GenreResponseDto updateGenre(Long id, GenreRequestDto genreDTO) {
        GenreEntity entity = genreRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("Genre kan niet worden geupdated met id: " + id));
        genreMapper.updateEntityFromDto(genreDTO, entity);
        GenreEntity saved = genreRepository.save(entity);
        return genreMapper.toDTO(saved);
    }

    public void deleteGenre(Long id){
        genreRepository.deleteById(id);
    }

}
