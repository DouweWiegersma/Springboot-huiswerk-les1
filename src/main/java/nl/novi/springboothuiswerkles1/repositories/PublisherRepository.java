package nl.novi.springboothuiswerkles1.repositories;
import nl.novi.springboothuiswerkles1.entities.PublisherEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PublisherRepository extends JpaRepository<PublisherEntity, Long> {

}
