package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.entity.Patient;
import com.hospital.service.PatientService;

@RestController
public class PatientController {
	
	@Autowired
	PatientService patientService;
	
	@PostMapping("/add-patient")
	public String createPatient(@RequestBody Patient patient) {
		
		return patientService.addPatient(patient);
	}
	
	@GetMapping("/get-patient")
	public List<Patient> getPatient(){
		return patientService.getAllPatient();
	}
	
	@DeleteMapping("/delete-patient/{id}")
	public String deleteByPatient(@PathVariable int id) {
		return patientService.deletePatient(id);
	}

}
