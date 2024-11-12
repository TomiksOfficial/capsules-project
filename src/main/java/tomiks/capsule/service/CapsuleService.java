package tomiks.capsule.service;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import tomiks.capsule.config.ReactConfig;
import tomiks.capsule.model.User;
import tomiks.capsule.model.capsule.Capsule;
import tomiks.capsule.model.capsule.CapsuleRequest;
import tomiks.capsule.model.capsule.CapsuleRequestDelete;
import tomiks.capsule.repository.CapsuleRepository;
import tomiks.capsule.repository.UserRepository;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class CapsuleService {
    private CapsuleRepository capsuleRepository;
    private UserRepository userRepository;
    private ReactConfig reactConfig;

    /**
     * Создаёт новую капсулу в базе данных
     *
     * @param capsuleRequest - содержит информацию для создания новой капсулы
     * @param user           - содержит данные о пользователе, создающем капсулу
     * @return возвращает созданную капсулу, либо null при неудаче создания капсулы
     */
    public Capsule createCapsule(CapsuleRequest capsuleRequest, User user) {
        if (capsuleRequest == null || user == null || !capsuleRequest.isValid()) {
            return null;
        }

        if (user.getId().equals(capsuleRequest.getTarget())) {
            return null;
        }

        User target = userRepository.findById(capsuleRequest.getTarget()).orElse(null);

        if (target == null) {
            return null;
        }

        Capsule capsule = new Capsule(capsuleRequest);

        capsule.setUser(user);
        capsule.setTarget(target);

        return capsuleRepository.save(capsule);
    }

    public List<Capsule> getSelfCapsules(User user) {

        if (user == null) {
            return null;
        }

        return capsuleRepository.findCapsulesByTargetAndModeratedIsTrue(user);
    }

    public List<Capsule> getSendCapsules(User user) {

        if (user == null) {
            return null;
        }

        return capsuleRepository.findCapsulesByUser(user);
    }

    public Capsule deleteCapsule(CapsuleRequestDelete capsule, User user) {

        if (user == null || capsule == null) {
            return null;
        }

        return capsuleRepository.deleteCapsuleById(capsule.getCapsuleId(), user.getId());
    }

    /**
     * Создаёт новую капсулу по ссылке в базе данных
     *
     * @param capsuleRequest - содержит информацию для создания новой капсулы
     * @param user           - содержит данные о пользователе, создающем капсулу
     * @return возвращает созданную капсулу, либо null при неудаче создания капсулы
     */
    public ResponseEntity<?> createCapsuleUrl(CapsuleRequest capsuleRequest, User user) {
        if (capsuleRequest == null || user == null || !capsuleRequest.isValid()) {
            return null;
        }

        if (user.getId().equals(capsuleRequest.getTarget())) {
            return null;
        }

        do {
            capsuleRequest.setUrl(UUID.randomUUID().toString());
        } while (capsuleRepository.findCapsuleByUrl(capsuleRequest.getUrl()) != null);

        Capsule capsule = new Capsule(capsuleRequest);

        capsule.setUser(user);

        return ResponseEntity.ok(capsuleRepository.save(capsule));
    }

    public HttpHeaders activateCapsule(String url, User user) throws URISyntaxException {
        if (user == null) {
            HttpHeaders headers = new HttpHeaders();

            try {
                headers.setLocation(new URI(reactConfig.getHost() + reactConfig.getLogin()));
            } catch (URISyntaxException e) {
                return null;
            }

            return headers;
        }

        if (url == null || url.isEmpty()) {
            return null;
        }

        Capsule capsule = capsuleRepository.findCapsuleByUrl(url);

        if (capsule == null) {
            return null;
        }

        capsule.setTarget(user);
        capsule.setUrl("");

        capsuleRepository.save(capsule);

        HttpHeaders headers = new HttpHeaders();

        try {
            headers.setLocation(new URI(reactConfig.getHost() + reactConfig.getCapsule_list()));
        } catch (URISyntaxException e) {
            return null;
        }

        return headers;
    }
}
