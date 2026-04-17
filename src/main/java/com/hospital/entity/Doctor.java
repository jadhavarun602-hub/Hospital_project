package com.hospital.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Doctor {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int doctorId;
	String doctorName;
	String doctorEmail;
	String doctorDoj;
	
	 @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
	  private List<Patient> patients;
	
	public int getDoctorId() {
		return doctorId;
	}
	public void setDoctorId(int doctorId) {
		this.doctorId = doctorId;
	}
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	public String getDoctorEmail() {
		return doctorEmail;
	}
	public void setDoctorEmail(String doctorEmail) {
		this.doctorEmail = doctorEmail;
	}
	public String getDoctorDoj() {
		return doctorDoj;
	}
	public void setDoctorDoj(String doctorDoj) {
		this.doctorDoj = doctorDoj;
	}
	public List<Patient> getPatient() {
		return patients;
	}
	public void setPatient(List<Patient> patient) {
		this.patients = patient;
	}
	
	
	
}
