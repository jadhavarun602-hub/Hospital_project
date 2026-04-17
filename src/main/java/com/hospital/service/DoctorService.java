package com.hospital.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hospital.entity.Doctor;
import com.hospital.repository.DoctorRepository;

@Service
public class DoctorService {
	
	@Autowired
	DoctorRepository doctorRepo;
	
	public String addDoctor(Doctor doctor) {
		doctorRepo.save(doctor);
		return "Doctor Added !";
	}
	
	public List<Doctor> getAllDoctor(){
		return doctorRepo.findAll();
	}
	
	public String deleteDoctor(int id) {
		doctorRepo.deleteById(id);
		return "Deleted !";
	}

}
