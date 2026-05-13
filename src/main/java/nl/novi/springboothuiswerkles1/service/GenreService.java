package nl.novi.springboothuiswerkles1.service;
import nl.novi.springboothuiswerkles1.dto.GenreDTO;
import nl.novi.springboothuiswerkles1.entities.GenreEntity;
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

    public List<GenreDTO> findAllGenres(){
//        Hier haal je een lijst op van GenreEntity objecten uit de database.
       List<GenreEntity> allEntities = genreRepository.findAll();
//        Met stream() begin je een verwerkings-pipeline op die lijst.
//        Met map() wordt elk GenreEntity één voor één omgezet naar een GenreDTO door de mapper.
//        Je kan de map ook zo schrijven:
//        .map(entity -> genreMapper.toDTO(entity))
//        Daarna wordt met toList() alles weer verzameld in een nieuwe lijst van DTO’s die je teruggeeft.
        return allEntities.stream().map(genreMapper::toDTO).toList();
    }

    public GenreDTO findGenreById(Long id){
//        Hier maak je een variabele van een Entity
//        In die variabele haal je een object op uit de repository die je opzoekt door middel van het id
        GenreEntity genreEntity = genreRepository.findById(id).orElseThrow(() -> new RuntimeException("Genre niet gevonden!"));
//        Vervolgens geef je dit object terug naar de client maar die zet je om naar een dto door middel van een mapper.
        return genreMapper.toDTO(genreEntity);
    }

    public GenreDTO createGenre(GenreDTO genreDTO){
//        hier maak je een variabele genreEntity waarbij je de genreDto die je mee geeft als parameter omzet naar een entity object
        GenreEntity genreEntity = genreMapper.toEntity(genreDTO);

//        hier sla je de nieuwe entity vervolgens op met genreRepository.save
//        En die nieuwe entity sla je in een variabele op (newEntity
        GenreEntity newEntity = genreRepository.save(genreEntity);
//        die variabele wordt weer omgezet naar een dto door de mapper
//        zodat de client dat weer terug krijgt.
        return genreMapper.toDTO(newEntity);
    }


    public GenreDTO updateGenre(Long id, GenreDTO genreDTO) {
//        hier haal je id op uit de repository
        GenreEntity entity = genreRepository.findById(id).orElseThrow(() -> new RuntimeException("Genre niet gevonden!"));

        // update bestaande entity via mapper
//        hier zeg je eigenlijk setEntity(genreDTO.getname)....
//        dit doet de mapper methode
        genreMapper.updateEntityFromDto(genreDTO, entity);

//        Door de mapper is de entity geupdated en kan je hem nu opslaan in de repository
        GenreEntity saved = genreRepository.save(entity);

//        hier map je de entity terug naar een dto zodat je die weer terug kan sturen naar de client
        return genreMapper.toDTO(saved);
    }


//    hier hoef je geen mapping toe te passen omdat je simpel weg gewoon een id verwijderd dus niks hoeft om te zetten.
    public void deleteGenre(Long id){
        genreRepository.deleteById(id);
    }

}
