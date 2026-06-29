package kr.ac.kopo.janrendel11.Web_Project.repository;

import kr.ac.kopo.janrendel11.Web_Project.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, String> {
}
