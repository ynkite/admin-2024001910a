package indusw.sba.admin2024001910a.service;

import indusw.sba.admin2024001910a.domain.Member;
import indusw.sba.admin2024001910a.repository.MemberRepository;
import org.springframework.stereotype.Service;

@Service    // Service 형 Spring Bean 임을 컴파일러/컨테이너에 알림
public class MemberServiceImpl implements MemberService {
    private MemberRepository memberRepository;
    public MemberServiceImpl(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Override
    public int create(Member m) {
        int ret = memberRepository.insert(m);
        return ret;
    }

    @Override
    public Member readOne(Member m) { return null; }
}