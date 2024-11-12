package tomiks.capsule.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@Data
@ConfigurationProperties(prefix = "react.urls")
public class ReactConfig {
    private String host;
    private String capsule_list;
    private String login;
}
