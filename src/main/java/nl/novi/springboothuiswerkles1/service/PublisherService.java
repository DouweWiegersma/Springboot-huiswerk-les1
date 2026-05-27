package nl.novi.springboothuiswerkles1.service;
import nl.novi.springboothuiswerkles1.dto.PublisherRequestDto;
import nl.novi.springboothuiswerkles1.dto.PublisherResponseDto;
import nl.novi.springboothuiswerkles1.entities.PublisherEntity;
import nl.novi.springboothuiswerkles1.exceptions.RecordNotFoundException;
import nl.novi.springboothuiswerkles1.mapper.PublisherMapper;
import nl.novi.springboothuiswerkles1.repositories.PublisherRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class PublisherService {


    private final PublisherMapper publisherMapper;
    private final PublisherRepository publisherRepository;

    public PublisherService(PublisherMapper publisherMapper, PublisherRepository publisherRepository) {
        this.publisherMapper = publisherMapper;
        this.publisherRepository = publisherRepository;
    }

    public List<PublisherResponseDto> findAllPublishers(){
        List<PublisherEntity> entity = publisherRepository.findAll();
        return entity.stream().map(publisherMapper::toDto).toList();
    }

    public PublisherResponseDto findPublisherId(Long id){
        PublisherEntity findId = publisherRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("Publisher niet gevonden met id: " + id));
        return publisherMapper.toDto(findId);
    }

    public PublisherResponseDto createPublisher(PublisherRequestDto input){
        if(input == null){
            throw new IllegalArgumentException("Publisher input mag niet leeg zijn");
        }
        else {
            PublisherEntity entity = publisherMapper.toEntity(input);
            publisherRepository.save(entity);
            return publisherMapper.toDto(entity);
        }}

    public PublisherResponseDto updatePublisher(Long id, PublisherRequestDto input){
        PublisherEntity entity = publisherRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("Genre kan niet worden geupdated met id: " + id));
        publisherMapper.update(entity, input);
        publisherRepository.save(entity);
        return publisherMapper.toDto(entity);
    }

    public void deletePublisher(Long id){
        publisherRepository.deleteById(id);
    }

}
