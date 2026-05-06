package indusw.sba.admin2024001910a.service;

import indusw.sba.admin2024001910a.domain.Member;

public interface MemberService {
   int create(Member m);
   Member readOne(Member m);
}
