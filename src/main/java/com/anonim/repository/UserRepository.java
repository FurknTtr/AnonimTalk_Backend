package com.anonim.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anonim.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Integer> {

}
