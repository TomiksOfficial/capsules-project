package tomiks.capsule.model.capsule;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CapsuleRequest {
    private String name;
    private String content;
    private Long created_date;
    private Long open_date;

    private Integer type;

    private String url = "";

//    private User user;

    private Long target = null;

    public boolean isValid() {
        return name != null &&
                !name.isEmpty() &&
                content != null &&
                !content.isEmpty() &&
                created_date != null &&
                open_date != null &&
                type != null &&
                url != null;
    }
}
