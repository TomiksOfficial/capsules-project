package tomiks.capsule.model.capsule;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CapsuleRequest {

    @NotNull
    @Min(4)
    private String name;

    @NotNull
    @Max(2048)
    private String content;

    @NotNull
    private Long createdDate;

    @NotNull
    private Long openDate;

    @NotNull
    private Integer type;

    @Null
    private String url = "";

    @NotNull(groups = WithoutUrl.class)
    @Null(groups = WithUrl.class)
    private Long target = null;

    public interface WithoutUrl {}

    public interface WithUrl {}
}
