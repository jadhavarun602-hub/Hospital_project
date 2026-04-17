package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.entity.Doctor;
import com.hospital.service.DoctorService;

@RestController
public class DoctorController {
	
	@Autowired
	DoctorService doctorService;
	
	
//	create a doctor
	@PostMapping("/add-dr")
	public String createDoctor(@RequestBody Doctor doctor) {
		
		return doctorService.addDoctor(doctor);
	}
	
//	get all doctors
	@GetMapping("/get-dr")
	public List<Doctor> getAll(){
		return doctorService.getAllDoctor();
	}
	
//	delete doctor
	@DeleteMapping("/delete-dr/{id}")
	public String delete(@PathVariable int id) {
		return doctorService.deleteDoctor(id);
	}

}
