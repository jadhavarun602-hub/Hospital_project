package com.hospital.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.entity.Patient;
import com.hospital.repository.PatientRepository;

@Service
public class PatientService {
	
	@Autowired
	PatientRepository patientRepo;
	
	public String addPatient(Patient patient) {
		patientRepo.save(patient);
		return "Patient Added !";
	}
	
	public List<Patient> getAllPatient(){
		return patientRepo.findAll();
	}
	
	public String deletePatient(int id) {
		patientRepo.deleteById(id);
		return "Deleted !";
	}

}
