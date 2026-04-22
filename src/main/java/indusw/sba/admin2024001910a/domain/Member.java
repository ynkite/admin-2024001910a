package indusw.sba.admin2024001910a.domain;

import lombok.*;
import org.springframework.context.annotation.Bean;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@ToString

public class Member {
    private long id;
    private String name;
    private String email;
    private String pw;

    @Bean(name="identifier")
    public Member getMember() {
        return new Member();
    }

}
