package indusw.sba.admin2024001910a.domain;

import lombok.*;
import org.springframework.context.annotation.Bean;

//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@EqualsAndHashCode
//@ToString
@Data
@Builder

public class Member {
    private long id;
    private String name;
    private String email;
    private String pw;

}
