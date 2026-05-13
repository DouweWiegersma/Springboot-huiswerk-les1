package nl.novi.springboothuiswerkles1.repositories;
import nl.novi.springboothuiswerkles1.entities.GenreEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GenreRepository extends JpaRepository<GenreEntity, Long>{

}
