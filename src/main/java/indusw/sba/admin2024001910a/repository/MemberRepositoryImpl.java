package indusw.sba.admin2024001910a.repository;

import indusw.sba.admin2024001910a.domain.Member;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;

@Repository
public class MemberRepositoryImpl implements MemberRepository {
    private JdbcTemplate jdbcTemplate;

    public MemberRepositoryImpl(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }
    @Override
    public int insert(Member domain) {
        String sql = "insert into member(name, pw, email) values(?, ?, ?)";
        try {
            jdbcTemplate.update(sql, domain.getName(), domain.getPw(), domain.getEmail());
            return 1;
        } catch (Exception e) {
            System.out.println(e);
            return 0;
        }
    }
}
