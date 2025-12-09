package com.codingshuttle.projects.airBnbApp.entity;

import java.time.Instant;

import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Getter;
import lombok.Setter;
import java.util.Set;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Getter
@Setter
public class Booking {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name="hotel_id", nullable=false)
	private Hotel hotel;
	
	@ManyToOne
	@JoinColumn(name="room_id", nullable=false)
	private Room room;
	
	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false)
	private User user;
	
	@Column(nullable=false)
	private Integer roomCounts;
	
	@Column(nullable=false)
	private Instant checkInDate;
	
	@Column(nullable=false)
	private Instant checkOutDate;
	
	 @CreationTimestamp
	private Instant cretedAt;
	
	@UpdateTimestamp
	private Instant updatedAt;
	
	@OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payment_id")
	private String payment;
	
	@Enumerated(EnumType.STRING)
    @Column(nullable = false)
	private String bookingStatus;
	
	
	@ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "booking_guest",
            joinColumns = @JoinColumn(name = "booking_id"),
            inverseJoinColumns = @JoinColumn(name = "guest_id")
    )
    private Set<Guest> guests;
	
	
}
