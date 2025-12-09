package com.codingshuttle.projects.airBnbApp.entity;

import jakarta.persistence.GenerationType;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class HotelContactInfo {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String  completeAddress;
	private String Location;
	private String email;
	private String phoneNumber;
	
	
	
}
