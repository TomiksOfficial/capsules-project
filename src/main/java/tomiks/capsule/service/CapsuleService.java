package tomiks.capsule.service;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import tomiks.capsule.config.ReactConfig;
import tomiks.capsule.model.ModerateCapsule;
import tomiks.capsule.model.User;
import tomiks.capsule.model.capsule.*;
import tomiks.capsule.repository.CapsuleRepository;
import tomiks.capsule.repository.ModerateCapsuleRepository;
import tomiks.capsule.repository.UserRepository;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class CapsuleService {
    private final ModerateCapsuleRepository moderateCapsuleRepository;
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

    public Capsule deleteCapsule(CapsuleRequestDelete capsuleRequest, User user) {

        if (user == null || capsuleRequest == null) {
            return null;
        }

        return capsuleRepository.deleteCapsuleById(capsuleRequest.getCapsuleId(), user.getId()).orElse(null);
    }

    /**
     * Создаёт новую капсулу по ссылке в базе данных
     *
     * @param capsuleRequest - содержит информацию для создания новой капсулы
     * @param user           - содержит данные о пользователе, создающем капсулу
     * @return возвращает созданную капсулу, либо null при неудаче создания капсулы
     */
    public Capsule createCapsuleUrl(CapsuleRequest capsuleRequest, User user) {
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

        return capsuleRepository.save(capsule);
    }

    public HttpHeaders activateCapsule(String url, User user) {
        HttpHeaders headers = new HttpHeaders();

        if (user == null) {
            try {
                headers.setLocation(new URI(reactConfig.getHost() + reactConfig.getLogin()));
            } catch (URISyntaxException e) {
                return null;
            }

            return headers;
        }

        Capsule capsule = capsuleRepository.findCapsuleByUrl(url);

        if (capsule == null) {
            return null;
        }

        capsule.setTarget(user);
        capsule.setUrl("");

        capsuleRepository.save(capsule);

        headers.setLocation(URI.create(reactConfig.getHost() + reactConfig.getCapsule_list()));

        return headers;
    }

    public Capsule getUserCapsule(Long id, User user) {
        if (id == null || user == null) {
            return null;
        }

        return capsuleRepository.findCapsuleByIdAndUser(id, user).orElse(null);
    }

    public Capsule updateCapsule(CapsuleRequestUpdate capsuleRequest, User user) {
        if (capsuleRequest == null || user == null) {
            return null;
        }

        Capsule capsule = getUserCapsule(capsuleRequest.getCapsuleId(), user);

        if (capsule == null || capsule.getOpen_date().after(new Date(System.currentTimeMillis()))) {
            return null;
        }

        capsule.setContent(capsuleRequest.getContent());
        capsule.setModerated(false);
        capsule.setEdited(true);

        return capsuleRepository.save(capsule);
    }

    public Capsule moderateCapsule(CapsuleRequestModerate capsuleRequest, User user) {
        if (capsuleRequest == null || user == null) {
            return null;
        }

        Capsule capsule = capsuleRepository.findCapsuleById(capsuleRequest.getCapsuleId()).orElse(null);

        if (capsule == null) {
            return null;
        }

        if (capsuleRequest.isApproved()) {
            capsule.setModerated(true);
            capsule.setEdited(false);

            return capsuleRepository.save(capsule);
        }

        capsule.setModerated(false);
        capsule.setEdited(false);

        ModerateCapsule moderateCapsule = new ModerateCapsule();

        moderateCapsule.setCapsule(capsule);
        moderateCapsule.setReject_type(capsuleRequest.getRejectType());
        moderateCapsule.setRejection_reason(capsuleRequest.getRejectionReason());
        moderateCapsule.setUser(user);

        moderateCapsuleRepository.save(moderateCapsule);

        return capsuleRepository.save(capsule);
    }
}
