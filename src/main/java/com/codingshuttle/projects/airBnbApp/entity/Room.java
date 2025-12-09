package com.codingshuttle.projects.airBnbApp.entity;

import java.math.BigDecimal;
import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.*;

public class Room {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name="hotel_Id", nullable=false)
	private Hotel hotel;
	
	@Column(nullable=false)
	private String type;
	
	@Column(nullable = false, precision = 10, scale = 2)
	private BigDecimal basePrice;
	
	@Column(columnDefinition = "TEXT[]")
	private String[] photos;
	
	@Column(columnDefinition = "TEXT[]")
	private String[]  amenities;
	
	@Column(nullable=false)
	private Integer totalCount;
	
	@Column(nullable=false)
	private Integer capacity;
	
	
	@CreationTimestamp
	@Column(updatable=false)
	private Instant createdAt;
	
	@UpdateTimestamp
	private Integer updatedAt;
	
	

}
