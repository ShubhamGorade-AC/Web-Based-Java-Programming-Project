package com.sbproject.safejourney.entities;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Data //or you can @Getter and @Setter
@Entity
@Table(name="user")
@Builder
public class User {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private	long u_id;
@Column(nullable=false)
private	String userName;
@Column(nullable=false,unique=true)
private	String email;
@Column(nullable=false)
private String password;
@Column(nullable=false,unique=true)
private String phoneNumber;
@Column(nullable=false)
private String address;
private LocalDateTime createdAt;
private LocalDateTime updatedAt;


//above annotation is discussed in books

@OneToMany(mappedBy="user",cascade=CascadeType.ALL,orphanRemoval=true)
@JsonIgnore
private List<Journey> journey;

@OneToMany(mappedBy="user" ,cascade=CascadeType.ALL,orphanRemoval=true)
@JsonIgnore
private List<EmergencyContact> emergencyContacts;

@PrePersist
public void prePersist1() {
	createdAt=LocalDateTime.now();
}
@PreUpdate
public void prePersist() {
	updatedAt=LocalDateTime.now();
}


}


//@OneToMany
//One user → many journeys

//mappedBy = "user" it tells “Journey entity has the foreign key” and says relation is owned by journey entity
//so in journey we right
//@ManyToOne
//private User user;



//(cascade = CascadeType.ALL) means Cascade ensures that operations on parent propagate to child entities.
//if user is deleted → journeys deleted

//orphanRemoval=true 
//see explanation
//User has 2 journeys:
//
//User
// ├── Journey1
// ├── Journey2
// 
// now i write   user.getJourneys().remove(journey1);
//👉 What happens?
//
//❌ Journey1 is removed from list
//❌ BUT still exists in database  This creates garbage data (orphan record)
//so,With orphanRemoval = true
//✔ Removed from list
//✔ ALSO deleted from database


//@JsonIgnore  doubt

