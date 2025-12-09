package com.codingshuttle.projects.airBnbApp.entity;

import jakarta.persistence.GenerationType;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Column;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Hotel {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable=false)
	private String name;
	
	
	private String city;
	
	@Column(columnDefinition="text[]")
	private String[] photos;
	
	@Column(columnDefinition="text[]")
	private String[] amenities;
	
	@CreationTimestamp
	private Instant createdAt;
	
	@UpdateTimestamp
	private Instant updatedAt;
	
	
	@Embedded
	private HotelContactInfo ContactInfo;
	
	@Column(nullable=false)
	private Boolean active;
	
	
	
}
