package com.anonim.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.anonim.entity.RoomEntity;

import jakarta.persistence.LockModeType;

public interface RoomRepository extends JpaRepository<RoomEntity, Integer> {

	
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("select r from RoomEntity r where r.id = :roomId")
	RoomEntity findRoomForUpdate(@Param("roomId") Integer roomId);
	
}
