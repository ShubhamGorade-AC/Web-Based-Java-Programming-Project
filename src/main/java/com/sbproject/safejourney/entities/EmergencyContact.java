package com.sbproject.safejourney.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="emergency_contacts")
public class EmergencyContact {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private long eId;
@Column(name="name",nullable=false)
private String name;
@Column(name="phone_number",nullable=false)
private String phoneNumber;
@Column(nullable=false)
private String email;
private String relationship;

@ManyToOne(fetch=FetchType.LAZY)
@JoinColumn(name="u_id")
@JsonIgnore
private User user;

}
