package com.example.demo.repository;

import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository   // Marks this as DAO layer
public interface UserRepository extends JpaRepository<User, Long> {

}
