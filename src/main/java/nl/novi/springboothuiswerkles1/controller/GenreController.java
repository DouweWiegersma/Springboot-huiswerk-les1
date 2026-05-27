package nl.novi.springboothuiswerkles1.controller;
import jakarta.validation.Valid;
import nl.novi.springboothuiswerkles1.dto.GenreRequestDto;
import nl.novi.springboothuiswerkles1.dto.GenreResponseDto;
import nl.novi.springboothuiswerkles1.service.GenreService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/genres")
public class GenreController {

    private final GenreService genreService;
    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }


    @GetMapping("/{id}")
    public ResponseEntity<GenreResponseDto> findGenreById(@PathVariable Long id) {
        GenreResponseDto genre = genreService.findGenreById(id);
        return ResponseEntity.status(HttpStatus.OK).body(genre);
    }

    @GetMapping
    public ResponseEntity<List<GenreResponseDto>> findAllGenres(){
        List<GenreResponseDto> getAll = genreService.findAllGenres();
    return ResponseEntity.status(HttpStatus.OK).body(getAll);
}

    @PostMapping
    public ResponseEntity<GenreResponseDto> createGenre(@Valid @RequestBody GenreRequestDto genreDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(genreService.createGenre(genreDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GenreResponseDto> updateGenre(
            @PathVariable Long id,
            @Valid @RequestBody GenreRequestDto dto) {
        GenreResponseDto updated = genreService.updateGenre(id, dto);
        return ResponseEntity.status(HttpStatus.OK).body(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGenre(@PathVariable Long id) {
        genreService.deleteGenre(id);
        return ResponseEntity.noContent().build();
    }

}
