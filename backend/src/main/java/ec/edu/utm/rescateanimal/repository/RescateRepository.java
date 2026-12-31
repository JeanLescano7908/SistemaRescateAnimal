package ec.edu.utm.rescateanimal.repository;

import ec.edu.utm.rescateanimal.model.Rescate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RescateRepository extends JpaRepository<Rescate, Long> {

}