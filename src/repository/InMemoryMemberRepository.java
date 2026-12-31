package repository;

import model.Member;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class InMemoryMemberRepository implements MemberRepository{

    private final Map<Integer, Member> members = new LinkedHashMap<>();

    @Override
    public boolean add(Member member) {

        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }

        if (members.containsKey(member.getId())) {
            return false;
        }

        members.put(member.getId(), member);
        return true;
    }

    @Override
    public Member findById(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("Member id should be greater than 0");
        }
        return members.get(id);

    }

    @Override
    public List<Member> findAll() {
        return new ArrayList<>(members.values());
    }
}
