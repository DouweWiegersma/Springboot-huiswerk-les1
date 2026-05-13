package nl.novi.springboothuiswerkles1.service;
import nl.novi.springboothuiswerkles1.dto.PublisherDTO;
import nl.novi.springboothuiswerkles1.entities.PublisherEntity;
import nl.novi.springboothuiswerkles1.mapper.PublisherMapper;
import nl.novi.springboothuiswerkles1.repositories.PublisherRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PublisherService {


    private final PublisherMapper publisherMapper;
    private final PublisherRepository publisherRepository;

    public PublisherService(PublisherMapper publisherMapper, PublisherRepository publisherRepository) {
        this.publisherMapper = publisherMapper;
        this.publisherRepository = publisherRepository;
    }

    public List<PublisherDTO> findAllPublishers(){
        List<PublisherEntity> entity = publisherRepository.findAll();
        return entity.stream().map(publisherMapper::toDto).toList();
    }

    public PublisherDTO findPublisherId(Long id){
        PublisherEntity findId = publisherRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Publisher id niet gevonden!"));
        return publisherMapper.toDto(findId);
    }

    public PublisherDTO createPublisher(PublisherDTO input){
        if(input == null){
            throw new IllegalArgumentException("Publisher input cannot be null");
        }
        else {
            PublisherEntity entity = publisherMapper.toEntity(input);
            publisherRepository.save(entity);
            return publisherMapper.toDto(entity);
        }
    }

    public PublisherDTO updatePublisher(Long id, PublisherDTO input){
        PublisherEntity entity = publisherRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Publisher id niet gevonden"));
        publisherMapper.update(entity, input);
        publisherRepository.save(entity);
        return publisherMapper.toDto(entity);
    }

    public void deletePublisher(Long id){
        publisherRepository.deleteById(id);
    }

}
