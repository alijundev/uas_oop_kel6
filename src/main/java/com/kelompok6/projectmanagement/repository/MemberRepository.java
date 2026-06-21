package com.kelompok6.projectmanagement.repository;

import java.util.List;
import com.kelompok6.projectmanagement.model.Member;

public interface MemberRepository {
    Member findById(int id);
    Member findByUsername(String username);
    List<Member> findAll();
    void save(Member member);
    void delete(int id);
}
