package com.example.library_manage_sys.repository;

import com.example.library_manage_sys.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {


    @Query(nativeQuery = true,value="select count(reg_id) from User")
    int getUserCount();

    User getByUsername(String username);

    @Query(nativeQuery = true,value = "SELECT * FROM User u where u.role='USER'")
    List<User> findAllBYRole();
}
