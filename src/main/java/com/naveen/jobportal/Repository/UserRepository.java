package com.naveen.jobportal.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.naveen.jobportal.Entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
