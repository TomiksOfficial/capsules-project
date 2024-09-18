package tomiks.capsule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tomiks.capsule.model.capsule.Capsule;

@Repository
public interface CapsuleRepository extends JpaRepository<Capsule, Long> {
}
