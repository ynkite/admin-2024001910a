package indusw.sba.admin2024001910a.domain;

import lombok.Builder;
import lombok.Data;


@Data // @Getter, @Setter @EqualAndHashCode, @ToString, @NoArgsConstructor 의 합 집합
@Builder // Builder Pattern을 사용한 설정

public class City {
    private int id;
    private String name;
    private String countryCode;
    private String district;
    private int population;
}
