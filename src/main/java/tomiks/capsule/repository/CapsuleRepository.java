package tomiks.capsule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tomiks.capsule.model.User;
import tomiks.capsule.model.capsule.Capsule;

import java.util.List;

@Repository
public interface CapsuleRepository extends JpaRepository<Capsule, Long> {
    List<Capsule> findCapsulesByTargetAndModeratedIsTrue(User target);
    List<Capsule> findCapsulesByUser(User user);
}
