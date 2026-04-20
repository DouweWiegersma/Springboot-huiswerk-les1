package nl.novi.springboothuiswerkles1.controller;


import nl.novi.springboothuiswerkles1.entities.Genre;
import nl.novi.springboothuiswerkles1.service.GenreService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
// Heb zowel ResponseStatus en ResponseEntity even gebruikt. Maakt het veel uit welke je gebruikt?

// Controller/RestController/Service/Repository/Component
// deze classen met deze annotaties er boven worden bij het opstarten van de app automatisch objecten van gemaakt.
// er bestaat maar één object van deze classen.
// Het wordt door spring aangemaakt, bewaart en beheert. Dit noemen we ook wel bean.

//Hier zeg je met RequestMapping base url = localhost:8080/genres
@RestController
@RequestMapping("/genres")
public class GenreController {

//    Hier maak je de referentie naar die genreService.
//    Hierdoor kan je die methoden gebruiken uit GenreService
    private final GenreService genreService;

//    Hier zeg je koppel GenreController aan GenreService
    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

//    Hier haal je dus het id uit de url met requestParam

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
//    het type moet hetzelfde type zijn als de methode findGenreById in de GenreSevice class
    public Genre findGenreById(@PathVariable Long id){
        return genreService.findGenreById(id);
//        in de return stuur je een id uit de parameter mee naar de service laag.
//        en krijg je vervolgens het genre object terug.
    }


//    hier zeg je geef me een lijst terug met alle genre objecten
//    hier hoef je geen requestparam of iets dergelijks te doen omdat je alles opvraagt.
    @GetMapping
    public ResponseEntity<List<Genre>> findAllGenres(){
        genreService.findAllGenres();
        return ResponseEntity.status(HttpStatus.OK).build();
    }

//    postMapping is bijna altijd met Requestbody
//    De frontend stuurt iets naar me toe namelijk een Genre object in json en die vertaald de @RequestBody naar java object.
//    Vervolgens wordt dat object in de return meegestuurd naar genreSevice class doormiddel van de createGenre methode.
//    En krijg je een succes code 200 ok terug met het gecreeerde genre object
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Genre createGenre(@RequestBody Genre create){
        return genreService.createGenre(create);
    }

//    Hier vervang je het hele object
//   De frontend stuurt een object van Genre weer mee met name en description dit wordt vertaald naar java object door @requestBody.
//    Door middel van @pathVariable zeg je ik moet op dit id zijn.
//    En in de return roep je die referentie private Genresevice genreservice weer aan.
//    Hier door kan je dus de methode updaateGenre gebruiken en wordt dat id geupdated wat in de pathvariable staat en de genreInput wat in de requestBody staat.
//   De methode retourneert het geupdatete Genre-object.
//   Standaard krijg je hierbij een HTTP 200 OK response terug.
    @PutMapping("/{id}")
    public ResponseEntity<Genre> updateGenre(@PathVariable Long id, @RequestBody Genre genreInput){
         genreService.updateGenre(id, genreInput);
            return ResponseEntity.status(HttpStatus.OK).build();
    }

//    hier haal je doormiddel van pathVariable de id uit de url deze geef je mee aan de genreSevice.deleteGenre mee.
//    Die doet er wat mee in dit geval wordt het verwijderd.
//    En je krijgt niks terug omdat het type void is.
    @DeleteMapping("/{id}")
    public void deleteGenre(@PathVariable Long id){
        genreService.deleteGenre(id);
        ResponseEntity.status(HttpStatus.NO_CONTENT).body("De Genre is succesvol verwijderd");
    }

//    deze getter heb je nodig anders werkt je referentie/link niet naar de service laag.
    public GenreService getGenreService() {
        return genreService;
    }
}

//@RequestParam gebruik je om te filteren via de URL query parameters.
//Bijvoorbeeld: name=horror
//Dit haalt alle Genre-objecten op waarvan het veld name gelijk is aan "horror".