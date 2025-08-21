package tomiks.capsule.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tomiks.capsule.model.User;
import tomiks.capsule.model.capsule.Capsule;

import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public interface CapsuleRepository extends JpaRepository<Capsule, Long> {
    List<Capsule> findCapsulesByTargetAndModeratedIsTrue(User target);
//    List<CapsuleBeforeOpenDate> findCapsule(User target);
    List<Capsule> findCapsulesByUser(User user);
    List<Capsule> findAllByModeratedIsFalseAndEditedIsTrue(Pageable pageable);
    List<Capsule> findAllByModeratedIsFalseAndEditedIsFalse(Pageable pageable);

    Optional<Capsule> findCapsuleById(Long id);
    Optional<Capsule> findCapsuleByIdAndUser(Long id, User user);

    @Modifying
    @Query("DELETE FROM Capsule c WHERE c.id = :id AND c.user.id = :userId AND c.openDate > CURRENT_DATE")
    int deleteCapsuleById(@Param("id") Long id, @Param("userId") Long userId);

    Capsule findCapsuleByUrl(String url);


}
