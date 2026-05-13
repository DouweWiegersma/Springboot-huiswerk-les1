package nl.novi.springboothuiswerkles1.controller;
import nl.novi.springboothuiswerkles1.dto.PublisherDTO;
import nl.novi.springboothuiswerkles1.service.PublisherService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/publisher")
public class PublisherController {

    private final PublisherService publisherService;

    public PublisherController( PublisherService publisherService) {
        this.publisherService = publisherService;
    }

    @GetMapping
    public ResponseEntity<List<PublisherDTO>> findAllPublishers(){
      List<PublisherDTO> allPublisherDTOS = publisherService.findAllPublishers();
      return ResponseEntity.status(HttpStatus.OK).body(allPublisherDTOS);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PublisherDTO> findPublisherById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(publisherService.findPublisherId(id));
    }

    @PostMapping
    public ResponseEntity<PublisherDTO> postPublisher(@RequestBody PublisherDTO dto){
        PublisherDTO newDTO = publisherService.createPublisher(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(newDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PublisherDTO> updatePublisher(@PathVariable Long id, @RequestBody PublisherDTO dto){
        PublisherDTO updatedDTO = publisherService.updatePublisher(id, dto);
        return ResponseEntity.status(HttpStatus.OK).body(updatedDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePublisher(@PathVariable Long id){
        publisherService.deletePublisher(id);
        return ResponseEntity.noContent().build();
    }



}
