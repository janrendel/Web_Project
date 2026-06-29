package kr.ac.kopo.janrendel11.Web_Project.service;

import kr.ac.kopo.janrendel11.Web_Project.entity.Member;
import kr.ac.kopo.janrendel11.Web_Project.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;

    public boolean isDuplicateId(String id) {
        return memberRepository.existsById(id);
    }

    public void register(Member member) {
        memberRepository.save(member);
    }

    public Member login(String id, String password) {
        Optional<Member> member = memberRepository.findById(id);
        if (member.isPresent() && member.get().getPassword().equals(password)) {
            return member.get();
        }
        return null;
    }
}
