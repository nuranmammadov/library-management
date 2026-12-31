package repository;

import model.Member;

import java.util.List;

public interface MemberRepository {

    boolean add(Member member);
    Member findById(int id);
    List<Member> findAll();
}
