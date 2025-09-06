package com.practice.practice.repository;

import com.practice.practice.Query.UserQuery;
import com.practice.practice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    @Query(value = """
            SELECT
                 d.id as id,
                 d.description as description,
                 d.name as name,
                 d.phone as phone,
                 d.email as email,
                 d.standard as standard
                 FROM student d
                 
            """,nativeQuery = true)
    List<UserQuery> findBYAll();
}
