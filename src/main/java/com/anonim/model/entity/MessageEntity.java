package com.anonim.entity;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class MessageEntity {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer messageId;
	
	@ManyToOne
	@JoinColumn(name = "room_id")
	private RoomEntity room;
	
	
	@ManyToOne
	@JoinColumn(name = "sender_id")
	private UserEntity sender;
	
	
	@Column
	private LocalDateTime time;
	
	@Column
	private String content;
	
	
	@PrePersist
	protected void onCreate() {
	   this.time = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS);
	}
	
	
}
