package com.anonim.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anonim.entity.RoomEntity;

public interface RoomRepository extends JpaRepository<RoomEntity, Integer> {

}
