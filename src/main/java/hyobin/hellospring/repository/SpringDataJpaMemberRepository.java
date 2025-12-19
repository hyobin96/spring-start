package hyobin.hellospring.repository;

import hyobin.hellospring.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// JpaRepository를 상속받으면 spring-data-jpa가 자동으로 구현체를 만들어서 Bean으로 등록해줌.
public interface SpringDataJpaMemberRepository extends JpaRepository<Member, Long>, MemberRepository {

//    @Override
//    Optional<Member> findByName(String name);
}
